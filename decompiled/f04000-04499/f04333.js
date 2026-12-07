function VirtualArray(arg0) {
  const obj = Object.create(new.target.prototype);
  closure_1 = obj;
  closure_0 = undefined;
  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  closure_0 = items;
  obj.size = items.length;
  obj.at = function at() { /* body not rendered: F8454 */ };
  return obj;
}
