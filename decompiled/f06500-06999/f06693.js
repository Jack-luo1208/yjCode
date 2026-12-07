function mapProtectedScreen(arg0) {
  closure_0 = arg0;
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  const Children = closure_3().Children;
  const toArrayResult = Children.toArray(arg0.children);
  const mapped = toArrayResult.map(() => { /* body not rendered: F9484 */ });
  obj.children = mapped.filter(Boolean);
  return obj;
}
