function getExactRoutes(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, obj);
  obj1.skipGenerated = true;
  closure_0 = arg0;
  const obj4 = { getSystemRoute() { /* body not rendered: F9703 */ } };
  const getRoutes = closure_2.getRoutes;
  HermesBuiltin.arraySpread(obj4, obj1);
  return getRoutes(arg0, obj4);
}
