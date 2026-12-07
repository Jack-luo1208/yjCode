function f10106(arg0) {
  const obj = { transfer: null };
  const items = [];
  items[0] = arg0;
  obj.transfer = items;
  return structuredClone(arg0, obj);
}
