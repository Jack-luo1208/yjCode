function getRegistry() {
  const obj = { sections: Object.keys(closure_1_7), runnables: null };
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, closure_1_6);
  obj.runnables = obj1;
  return obj;
}
