import struct
d=open('bundle.bin','rb').read()
# find a long run of u32 pairs (a,b) with a increasing and 0<b<200
best=(0,0)
start=0
for i in range(0x200,0x60000-8,4):
    ok=0
    prev=-1
    for j in range(i,min(i+8*200,0x60000),8):
        a,b=struct.unpack_from('<II',d,j)
        if a<=prev or not (0<b<200): break
        prev=a; ok+=1
    if ok>best[0]: best=(ok,i)
print('longest plausible run:',best[0],'entries at',hex(best[1]))
i=best[1]
for j in range(i,i+8*12):
    a,b=struct.unpack_from('<II',d,j)
    print(hex(j),a,b)
