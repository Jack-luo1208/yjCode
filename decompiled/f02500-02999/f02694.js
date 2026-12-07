function Blob() {
  let items = arg0;
  const prototype = new.target.prototype;
  if (arg0 >= undefined) {
    items = [];
  }
  const obj = Object.create(prototype);
  const _default = closure_1_0(closure_1_1[0]).default;
  obj.data = _default.createFromParts(items, arg1).data;
  return obj;
}
