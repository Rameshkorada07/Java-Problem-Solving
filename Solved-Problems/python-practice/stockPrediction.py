# fuzzy_stock.py
# Run with Python 3.x after installing:
# pip install numpy scipy matplotlib networkx scikit-fuzzy

import numpy as np
import skfuzzy as fuzz
from skfuzzy import control as ctrl

# 1) Define universes
momentum = ctrl.Antecedent(np.linspace(-1, 1, 101), 'momentum')   # normalized -1..1
rsi      = ctrl.Antecedent(np.linspace(0, 100, 101), 'rsi')       # 0..100
volume   = ctrl.Antecedent(np.linspace(0, 3, 101), 'volume')      # ratio today/avg (0..3)
output   = ctrl.Consequent(np.linspace(-1, 1, 101), 'score')      # -1 sell ... +1 buy

# 2) Membership functions (overlapping for safety)
momentum['neg'] = fuzz.trimf(momentum.universe, [-1, -1, 0])
momentum['neu'] = fuzz.trimf(momentum.universe, [-0.3, 0, 0.3])
momentum['pos'] = fuzz.trimf(momentum.universe, [0, 1, 1])

rsi['low']  = fuzz.trapmf(rsi.universe, [0, 0, 25, 40])
rsi['mid']  = fuzz.trimf(rsi.universe, [30, 50, 70])
rsi['high'] = fuzz.trapmf(rsi.universe, [60, 75, 100, 100])

volume['low']  = fuzz.trapmf(volume.universe, [0, 0, 0.6, 0.9])
volume['norm'] = fuzz.trimf(volume.universe, [0.7, 1.0, 1.3])
volume['high'] = fuzz.trapmf(volume.universe, [1.1, 1.4, 3, 3])

output['strong_sell'] = fuzz.trimf(output.universe, [-1, -1, -0.6])
output['sell']        = fuzz.trimf(output.universe, [-0.8, -0.5, -0.2])
output['hold']        = fuzz.trimf(output.universe, [-0.1, 0, 0.1])
output['buy']         = fuzz.trimf(output.universe, [0.2, 0.5, 0.8])
output['strong_buy']  = fuzz.trimf(output.universe, [0.6, 1, 1])

# 3) Rules
rules = [
    ctrl.Rule(momentum['pos'] & rsi['mid'] & volume['norm'], output['buy']),
    ctrl.Rule(momentum['pos'] & rsi['low'], output['strong_buy']),
    ctrl.Rule(momentum['neg'] & rsi['high'] & volume['high'], output['strong_sell']),
    ctrl.Rule(momentum['neu'] & rsi['mid'], output['hold']),
    ctrl.Rule(momentum['neg'] & volume['norm'], output['sell']),
    ctrl.Rule(rsi['high'] & momentum['pos'], output['hold'])   # avoid chasing
]

# 4) Build system
system = ctrl.ControlSystem(rules)
sim = ctrl.ControlSystemSimulation(system)

# 5) Example input
sim.input['momentum'] = 0.8   # strong positive
sim.input['rsi']      = 55    # medium RSI
sim.input['volume']   = 1.2   # slightly high volume

# 6) Compute
sim.compute()

# 7) Output handling
if 'score' in sim.output:
    s = sim.output['score']
    print("Fuzzy score:", round(s, 3))   # numeric in [-1,1]
    action = 'Buy' if s > 0.25 else ('Sell' if s < -0.25 else 'Hold')
    print("Action:", action)
else:
    print("⚠️ No output was produced — adjust membership functions or inputs.")

# 8) Optional: visualize membership activations
# Uncomment below to see plots
# momentum.view(sim=sim)
# rsi.view(sim=sim)
# volume.view(sim=sim)
# output.view(sim=sim)

# If using plots, add:
# import matplotlib.pyplot as plt
# plt.show()
