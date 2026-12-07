function appendStackSearchBarPropsToOptions(arg0, arg1) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.headerShown = true;
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, arg1);
  obj.headerSearchBarOptions = obj1;
  return obj;
}
