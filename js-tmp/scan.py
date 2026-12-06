import re
raw=open('hd.js','rb').read().decode('utf-8','replace')
lits=sorted(set(re.findall(r"'models\.[A-Za-z]+'", raw[13816000:13860000])))
print('models-screen literals in code:', len(lits))
for l in lits: print(' ', l)
print()
lits2=sorted(set(re.findall(r"'providers\.[A-Za-z]+'", raw[13070000:13110000])))
print('providers-screen literals in code:', len(lits2))
for l in lits2: print(' ', l)
