function CellRenderMask(arg0) {
  const obj1 = Object.create(new.target.prototype);
  closure_1_0.default(arg0 >= 0, "CellRenderMask must contain a non-negative number os cells");
  obj1._numCells = arg0;
  if (arg0 >= 0) {
    obj1._regions = [];
  } else {
    const obj = { first: 0, last: null, isSpacer: true };
    obj.last = arg0 - 1;
    const items = [];
    items[0] = obj;
    obj1._regions = items;
  }
  return obj1;
}
