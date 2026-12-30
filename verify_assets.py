import json,zipfile,sys,pathlib
v=zipfile.ZipFile(sys.argv[1]);z=zipfile.ZipFile(next(pathlib.Path('build/libs').glob('*.jar')))
def path(s,kind,ext):
 ns,_,key=s.partition(':')
 if not key:ns,key='minecraft',ns
 return 'assets/'+ns+'/'+kind+'/'+key+'.'+ext
def read(s):
 return json.loads((z if s in z.namelist() else v).read(s))
def check(name):
 d=read(path(name,'models','json'));tex=d.get('textures',{})
 while 'parent' in d:
  d=read(path(d['parent'],'models','json'));tex={**d.get('textures',{}),**tex}
 colors=set()
 for e in d['elements']:
  for f in e['faces'].values():
   key=f['texture']
   for _ in range(5):
    if not key.startswith('#'):break
    key=tex[key[1:]]
   p=path(key,'textures','png')
   assert p in z.namelist() or p in v.namelist(),p
   colors.add(f.get('tintindex',-1))
 return colors
states=[n for n in z.namelist() if '/blockstates/' in n and n.endswith('.json')]
for n in states:
 d=read(n); vanilla=json.loads(v.read(n))
 if 'variants' in d:assert d['variants'].keys()==vanilla['variants'].keys(),n
 for x in d.get('variants',{}).values():assert 0 in check(x['model']),n
 if 'multipart' in d:
  pot,flower=[check(x['apply']['model']) for x in d['multipart']]
  assert pot=={-1} and flower=={-1,0},n
assert len(states)==30 and not any('probe/' in n for n in z.namelist())
print('PASS',len(states),'blockstates, model and texture references, 13 pots with untinted base')
