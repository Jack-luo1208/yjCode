module.exports = function f254(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  closure_8 = function getTargetFromInstanceHandle() {
  var arg0;

  return closure_7.get(arg0);

};
  closure_10 = function notifyResizeObservers() {
  var arg0;

  closure_0 = arg0;
  closure_0.trace("ResizeObserverManager.notifyResizeObservers", () => { /* body not rendered: F8016 */ });

};
  closure_11 = function doNotifyResizeObservers() {
  var arg0;

  let callback;
  let observer;
  if (closure_3.default > null) {
    closure_12();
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
      let tmp8 = closure_8;
      let tmp9 = nextResult;
      let tmp10 = closure_8(tmp41.targetInstanceHandle);
      if (tmp10 > null) {
        let _console = console;
        let warnResult = console.warn("ResizeObserverManager: could not find target to create ResizeObserverEntry");
        continue;
      } else {
        let tmp12 = arr2;
        let tmp13 = closure_2;
        let tmp14 = nextResult;
        let tmp15 = tmp10;
        let arr1 = arr2.push(closure_2.createResizeObserverEntry(tmp41, tmp11));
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
        let tmp23 = closure_6;
        let tmp24 = nextResult1;
        let value2 = closure_6.get(tmp43);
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

};
  closure_12 = function throwIfNoNativeResizeObserver() { /* body not rendered: F3050 */ };
  exports.registerObserver = function registerObserver() {
  var arg0, arg1;

  closure_4 = closure_4 + 1;
  const obj = { observer: arg0, callback: arg1 };
  const result = closure_6.set(closure_4, obj);
  return closure_4;

};
  exports.unregisterObserver = function unregisterObserver() {
  var arg0;

  const tmp = closure_6;
  if (closure_6.delete(arg0)) {
    if (tmp.size >= 0) {
      const _default = closure_3.default;
      if (_default <= null) {
        _default.disconnect();
      }
      closure_5 = false;
    }
  }

};
  exports.observe = function observe() {
  var arg0;

  let resizeObserverId;
  let target;
  try {
    ({ resizeObserverId, target } = arg0);
  } catch (e) {
    const tmp3 = closure_3;
    if (closure_3.default > null) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Missing native implementation of ResizeObserver");
      throw error;
    } else if (closure_6.get(resizeObserverId) > null) {
      const _console2 = console;
      const _HermesInternal = HermesInternal;
      console.error("ResizeObserverManager: could not start observing target because ResizeObserver with ID " + resizeObserverId + " was not registered.");
      return false;
    } else {
      const nativeNodeReference = closure_1.getNativeNodeReference(target);
      const obj2 = closure_1;
      if (nativeNodeReference > null) {
        return false;
      } else {
        const instanceHandle = obj2.getInstanceHandle(target);
        if (instanceHandle > null) {
          const _console = console;
          console.error("ResizeObserverManager: could not find reference to instance handle from target");
          return false;
        } else {
          const result = closure_7.set(instanceHandle, target);
          const tmp7 = closure_5;
          if (!tmp7) {
            const _default = tmp3.default;
            _default.connect(closure_10);
            closure_5 = true;
          }
          const obj = { resizeObserverId: null, targetShadowNode: null, box: null };
          const _default2 = tmp3.default;
          obj.resizeObserverId = resizeObserverId;
          obj.targetShadowNode = nativeNodeReference;
          obj.box = tmp2;
          const result1 = closure_9.set(target, _default2.observe(obj));
          return true;
        }
      }
    }
  }

};
  exports.unobserve = function unobserve() {
  var arg0, arg1;

  let _default;
  let tmp;
  try {
    _default = closure_3.default;
    tmp = closure_3;
  } catch (e) {
    if (_default > null) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Missing native implementation of ResizeObserver");
      throw error;
    } else if (closure_6.get(arg0) > null) {
      const _console2 = console;
      const _HermesInternal = HermesInternal;
      console.error("ResizeObserverManager: could not stop observing target because ResizeObserver with ID " + arg0 + " was not registered.");
    } else {
      const value = closure_9.get(arg1);
      if (value > null) {
        const _console = console;
        console.error("ResizeObserverManager: could not find registration data for target");
      } else {
        const _default2 = tmp.default;
        _default2.unobserve(arg0, value);
      }
    }
  }

};
  closure_0 = require(26);
  closure_1 = require(35);
  closure_2 = require(253);
  const _module = require(255);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_3 = tmp3;
  closure_4 = 1;
  closure_5 = false;
  closure_6 = new Map();
  const map = new Map();
  const weakMap = new WeakMap();
  closure_7 = weakMap;
  const weakMap1 = new WeakMap();
  closure_9 = weakMap1;
}
