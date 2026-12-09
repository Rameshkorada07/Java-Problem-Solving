def LM_dist(stalls,cows):
    stalls.sort()
    low=0
    high=10**9
    while low<=high:
        mid=(low+high)//2
        count=1
        prev_stall = stalls[0]
        for i in stalls:
            if i-prev_stall >= mid:
                count+=1
                prev_stall=i
        if count >= cows:
            ans=mid
            low=mid+1
        else:
            high=mid-1
    return ans

stalls=[1,2,4,8,10]
cows=3
print("Largest mimimum distance:")
print(LM_dist(stalls,cows))                 
