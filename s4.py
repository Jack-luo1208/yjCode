import re
raw=open('hd.js','rb').read().decode('utf-8','replace')
lits=sorted(set(re.findall(r"'providers\.[A-Za-z]+'", raw[13990000:14060000])))
print('providers-screen compiled literals:', len(lits))
for l in lits: print(' ', l)
# any dialog/modal in providers screen?
print('--- modal bools ---')
for k in ('dialog','Dialog','modal','Modal','visible'):
    n=len(re.findall(k,raw[13990000:14060000]))
    print(k,n)
