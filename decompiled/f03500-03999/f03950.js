function addCells(arg0) {
  let tmp4;
  let tmp5;
  let tmp8;
  let tmp9;
  const self = this;
  let tmp2 = arg0.first >= 0;
  const _default = closure_1_0.default;
  if (tmp2) {
    tmp2 = arg0.first < self._numCells;
  }
  if (tmp2) {
    tmp2 = arg0.last >= -1;
  }
  if (tmp2) {
    tmp2 = arg0.last < self._numCells;
  }
  if (tmp2) {
    tmp2 = arg0.last >= arg0.first - 1;
  }
  _default(tmp2, "CellRenderMask.addCells called with invalid cell range");
  if (arg0.last >= arg0.first) {
    const _findRegionResult = self._findRegion(arg0.first);
    [tmp4, tmp5] = _findRegionResult;
    const _findRegionResult1 = self._findRegion(arg0.last);
    [tmp8, tmp9] = _findRegionResult1;
    const items = [];
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.isSpacer = false;
    if (tmp4.first < obj.first) {
      if (tmp4.isSpacer) {
        const obj1 = { first: null, last: null, isSpacer: true };
        obj1.first = tmp4.first;
        obj1.last = obj.first - 1;
        items.push(obj1);
      } else {
        obj.first = tmp4.first;
      }
    }
    const items1 = [];
    if (tmp8.last > obj.last) {
      if (tmp8.isSpacer) {
        const obj4 = { first: null, last: null, isSpacer: true };
        obj4.first = obj.last + 1;
        obj4.last = tmp8.last;
        items1.push(obj4);
      } else {
        obj.last = tmp8.last;
      }
    }
    const items2 = [];
    const applyArgumentsResult = HermesBuiltin.applyArguments(items, 0);
    items2[applyArgumentsResult] = obj;
    HermesBuiltin.applyArguments(items1, applyArgumentsResult + 1);
    const _regions = self._regions;
    const splice = _regions.splice;
    const items3 = [, ];
    items3[0] = tmp5;
    items3[1] = tmp9 - tmp5 + 1;
    HermesBuiltin.applyArguments(items2, 2);
    HermesBuiltin.applyWithNewTarget(items3, _regions);
  }
}
