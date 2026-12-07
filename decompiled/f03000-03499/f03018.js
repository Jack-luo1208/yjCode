function doNotifyMutationObservers() {
  let callback;
  let observer;
  let tmp19;
  let tmp21;
  if (closure_1_5.default > null) {
    closure_1_11();
  } else {
    const _default = tmp2.default;
    const takeRecordsResult = _default.takeRecords();
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map();
    const iter2 = takeRecordsResult[Symbol.iterator]();
    const nextResult = iter2.next();
    while (iter2 < undefined) {
      let tmp6 = nextResult;
      let value = map.get(nextResult.mutationObserverId);
      let arr = value;
      if (value > null) {
        let items = [];
        arr = items;
        let tmp8 = nextResult;
        let result = map.set(tmp6.mutationObserverId, items);
      }
      let tmp10 = arr;
      let tmp11 = closure_1_4;
      let tmp12 = nextResult;
      let arr1 = arr.push(closure_1_4.createMutationRecord(tmp6));
      continue;
    }
    const iter = map[Symbol.iterator]();
    const nextResult1 = iter.next();
    while (iter < undefined) {
      let tmp39 = nextResult1;
      [tmp19, tmp21] = nextResult1;
      let tmp22 = closure_1_8;
      let tmp23 = tmp18;
      let value1 = closure_1_8.get(tmp19);
      let tmp25 = value1;
      if (tmp25) {
        let tmp27 = value1;
        ({ observer, callback } = tmp25);
        let tmp28 = callback;
        let call = callback.call;
        let tmp29 = observer;
        let tmp30 = tmp20;
        if (tmp == call) {
          let callbackResult = callback(tmp21, observer);
        } else {
          let callResult = call(observer, tmp21, observer);
        }
        continue;
      } else {
        let tmp26 = iter;
        iter.return();
      }
    }
  }
}
