import struct
d=open('bundle.bin','rb').read()
TOTAL=len(d)
off=76
while off+8<=TOTAL:
    tag,hsize,size=struct.unpack_from('<HHI',d,off)
    if size==0 or off+size>TOTAL or hsize<8 or hsize>size:
        print('stop at',hex(off),'tag',hex(tag),'hsize',hsize,'size',size); break
    print('off',hex(off),'tag',hex(tag),'hsize',hsize,'size',size,'ends',hex(off+size))
    if tag in (0x32,0x31,0x30):
        print('   *** candidate string/filename table at',hex(off))
    off+=size
print('final off',hex(off),'file',hex(TOTAL))
