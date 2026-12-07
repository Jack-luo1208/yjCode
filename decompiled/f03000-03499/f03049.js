function doNotifyResizeObservers(arg0) {
  let callback;
  let observer;
  if (closure_1_3.default > null) {
    closure_1_12();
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
      let tmp41 = nextResult;
      let value = map.get(nextResult.resizeObserverId);
      let arr2 = value;
      if (value > null) {
        let items = [];
        arr2 = items;
        let tmp6 = nextResult;
        let result = map.set(tmp41.resizeObserverId, items);
      }
      let tmp8 = closure_1_8;
      let tmp9 = nextResult;
      let tmp10 = closure_1_8(tmp41.targetInstanceHandle);
      if (tmp10 > null) {
        let _console = console;
        let warnResult = console.warn("ResizeObserverManager: could not find target to create ResizeObserverEntry");
        continue;
      } else {
        let tmp12 = arr2;
        let tmp13 = closure_1_2;
        let tmp14 = nextResult;
        let tmp15 = tmp10;
        let arr1 = arr2.push(closure_1_2.createResizeObserverEntry(tmp41, tmp11));
        continue;
      }
      continue;
    }
    const _Array = Array;
    const arr3 = Array.from(map.keys());
    const sorted = arr3.sort(function() { /* body not rendered: F8017 */ });
    const iter = sorted[Symbol.iterator]();
    const nextResult1 = iter.next();
    while (iter < undefined) {
      let tmp43 = nextResult1;
      let value1 = map.get(nextResult1);
      let tmp45 = value1;
      if (value1 > null) {
        continue;
      } else {
        let tmp23 = closure_1_6;
        let tmp24 = nextResult1;
        let value2 = closure_1_6.get(tmp43);
        let tmp26 = value2;
        if (tmp26) {
          let tmp27 = value2;
          ({ observer, callback } = tmp26);
          let tmp28 = callback;
          let call = callback.call;
          let tmp29 = observer;
          let tmp30 = value1;
          if (tmp == call) {
            let callbackResult = callback(tmp45, observer);
          } else {
            let callResult = call(observer, tmp45, observer);
          }
          continue;
        }
        continue;
      }
      continue;
    }
    const tmp33 = arg0;
    if (tmp33) {
      const _console2 = console;
      console.error("ResizeObserver loop completed with undelivered notifications.");
    }
  }
}
