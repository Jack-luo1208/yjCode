import struct
d=open('bundle.bin','rb').read(); T=len(d)
for S in range(0x28,0x180,4):
    off=S; ok=True; n=0
    while off+8<=T:
        tag,hs,size=struct.unpack_from('<HHI',d,off)
        if tag>0x40 or hs<8 or hs>64 or size<8 or off+size>T: break
        n+=1; off+=size
        if n>40: break
    if off==T and n>1:
        print('start',hex(S),'chunks',n,'walk ends at file end')
