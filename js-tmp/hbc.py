import struct
d=open('bundle.bin','rb').read()
magic=bytes.fromhex('c61fbc03c1031 91f'.replace(' ',''))
print('size',len(d),'magic-ok', d[:8]==bytes.fromhex('c61fbc03c103191f'))
off=8
for i in range(8):
    if off+8>len(d): break
    tag,hsize,size=struct.unpack_from('<HHI',d,off)
    print('chunk',i,'off',hex(off),'tag',hex(tag),'hsize',hsize,'size',size)
    if tag & 0xfff != 0: break
    off += size
    if hsize==0: break
