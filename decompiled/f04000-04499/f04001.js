function _onUpdateSync(arg0, arg1, arg2, arg3) {
  let tmp12;
  let tmp14;
  let tmp4;
  let tmp6;
  const self = this;
  closure_2 = this;
  closure_1 = arg0;
  closure_0 = arg3;
  const found = arg1.filter(function() { /* body not rendered: F8271 */ });
  const _viewableItems = this._viewableItems;
  const map = new Map(found.map(() => { /* body not rendered: F8272 */ }));
  const items = [];
  const iter = map[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp2 = nextResult;
    [tmp4, tmp6] = nextResult;
    let tmp7 = tmp3;
    if (!_viewableItems.has(tmp4)) {
      let tmp8 = tmp5;
      let arr1 = items.push(tmp6);
    }
    continue;
  }
  const iter2 = _viewableItems[Symbol.iterator]();
  const nextResult1 = iter2.next();
  while (iter2 < undefined) {
    let tmp22 = nextResult1;
    [tmp12, tmp14] = nextResult1;
    let tmp15 = tmp11;
    if (!map.has(tmp12)) {
      let obj1 = {};
      let tmp16 = tmp13;
      let tmp17 = obj1;
      let push = items.push;
      let arraySpreadResult = HermesBuiltin.arraySpread(obj1, tmp14);
      obj1.isViewable = false;
      let arr3 = push(obj1);
    }
    continue;
  }
  if (items.length > 0) {
    self._viewableItems = map;
    const obj4 = { viewableItems: null, changed: null, viewabilityConfig: null };
    const _Array = Array;
    obj4.viewableItems = Array.from(map.values());
    obj4.changed = items;
    obj4.viewabilityConfig = self._config;
    arg2(obj4);
  }
}
