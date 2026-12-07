function doNotifyIntersectionObservers() {
  let callback;
  let observer;
  let tmp23;
  let tmp25;
  if (closure_1_3.default > null) {
    closure_1_13();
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
      let tmp43 = nextResult;
      let value = map.get(nextResult.intersectionObserverId);
      let arr2 = value;
      if (value > null) {
        let items = [];
        arr2 = items;
        let tmp6 = nextResult;
        let result = map.set(tmp43.intersectionObserverId, items);
      }
      let tmp8 = closure_1_9;
      let tmp9 = nextResult;
      let tmp10 = closure_1_9(tmp43.targetInstanceHandle);
      if (tmp10 > null) {
        let _console = console;
        let warnResult = console.warn("Could not find target to create IntersectionObserverEntry");
        continue;
      } else {
        let tmp12 = arr2;
        let tmp13 = closure_1_2;
        let tmp14 = nextResult;
        let tmp15 = tmp10;
        let arr1 = arr2.push(closure_1_2.createIntersectionObserverEntry(tmp43, tmp11));
        continue;
      }
      continue;
    }
    const iter = map[Symbol.iterator]();
    const nextResult1 = iter.next();
    while (iter < undefined) {
      let tmp45 = nextResult1;
      [tmp23, tmp25] = nextResult1;
      let tmp26 = closure_1_7;
      let tmp27 = tmp22;
      let value1 = closure_1_7.get(tmp23);
      let tmp29 = value1;
      if (tmp29) {
        let tmp31 = value1;
        ({ observer, callback } = tmp29);
        let tmp32 = callback;
        let call = callback.call;
        let tmp33 = observer;
        let tmp34 = tmp24;
        if (tmp == call) {
          let callbackResult = callback(tmp25, observer);
        } else {
          let callResult = call(observer, tmp25, observer);
        }
        continue;
      } else {
        let tmp30 = iter;
        iter.return();
      }
    }
  }
}
