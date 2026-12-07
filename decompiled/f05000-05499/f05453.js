function createMark(arg0, arg1) {
  const obj = { entryType: "mark", name: arg0, startTime: performance.now(), duration: 0, detail: arg1 };
  closure_0 = obj;
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, obj);
  obj1.toJSON = function toJSON() { /* body not rendered: F8878 */ };
  return obj1;
}
