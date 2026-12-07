module.exports = function f249(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_9 = function notifyMutationObservers() {

  closure_0.trace("MutationObserverManager.notifyMutationObservers", closure_10);

};
  } catch (e) {
    let tmp7;
    let tmp9;
    closure_10 = function doNotifyMutationObservers() {

  let callback;
  let observer;
  let tmp19;
  let tmp21;
  if (closure_5.default > null) {
    closure_11();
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
      let tmp11 = closure_4;
      let tmp12 = nextResult;
      let arr1 = arr.push(closure_4.createMutationRecord(tmp6));
      continue;
    }
    const iter = map[Symbol.iterator]();
    const nextResult1 = iter.next();
    while (iter < undefined) {
      let tmp39 = nextResult1;
      [tmp19, tmp21] = nextResult1;
      let tmp22 = closure_8;
      let tmp23 = tmp18;
      let value1 = closure_8.get(tmp19);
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

};
    closure_11 = function warnNoNativeMutationObserver() {

  closure_2.default("missing-native-mutation-observer", "Missing native implementation of MutationObserver");

};
    const _Object = Object;
    exports.registerObserver = function registerObserver() {
  var arg0, arg1;

  closure_6 = closure_6 + 1;
  const obj = { observer: arg0, callback: arg1 };
  const result = closure_8.set(closure_6, obj);
  return closure_6;

};
    exports.unregisterObserver = function unregisterObserver() {
  var arg0;

  const tmp = closure_8;
  if (closure_8.delete(arg0)) {
    if (tmp.size >= 0) {
      const _default = closure_5.default;
      if (_default <= null) {
        _default.disconnect();
      }
      closure_7 = false;
    }
  }

};
    exports.observe = function observe() {
  var arg0;

  const mutationObserverId = arg0.mutationObserverId;
  const tmp3 = closure_5;
  if (closure_5.default > null) {
    closure_2.default("missing-native-mutation-observer", "Missing native implementation of MutationObserver");
  } else if (closure_8.get(mutationObserverId) > null) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("MutationObserverManager: could not start observing target because MutationObserver with ID " + mutationObserverId + " was not registered.");
  } else {
    const nativeNodeReference = closure_3.getNativeNodeReference(tmp);
    if (nativeNodeReference <= null) {
      const tmp6 = closure_7;
      if (!tmp6) {
        const _default = tmp3.default;
        _default.connect(closure_9, closure_1.getPublicInstanceFromInternalInstanceHandle);
        closure_7 = true;
      }
      const obj = { mutationObserverId: null, targetShadowNode: null, subtree: null };
      const _default2 = tmp3.default;
      obj.mutationObserverId = mutationObserverId;
      obj.targetShadowNode = nativeNodeReference;
      obj.subtree = tmp2;
      _default2.observe(obj);
    }
  }

};
    exports.unobserveAll = function unobserveAll() {
  var arg0;

  if (closure_5.default > null) {
    closure_2.default("missing-native-mutation-observer", "Missing native implementation of MutationObserver");
  } else if (closure_8.get(arg0) > null) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("MutationObserverManager: could not disconnect MutationObserver with ID " + arg0 + " because it was not registered.");
  } else {
    const _default = tmp.default;
    _default.unobserveAll(arg0);
  }

};
    closure_0 = require(26);
    closure_1 = require(38);
    const _module = require(29);
    if (!_module) {
      const obj = { default: null };
      obj.default = _module;
      tmp7 = obj;
    } else {
      tmp7 = _module;
    }
    closure_2 = tmp7;
    closure_3 = require(35);
    closure_4 = require(248);
    const _module1 = require(249);
    if (!_module1) {
      const obj1 = { default: null };
      obj1.default = _module1;
      tmp9 = obj1;
    } else {
      tmp9 = _module1;
    }
    closure_5 = tmp9;
    closure_6 = 1;
    closure_7 = false;
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map();
    closure_8 = map;
  }
}
