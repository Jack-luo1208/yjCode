module.exports = function f244(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_9 = function getTargetFromInstanceHandle() {
  var arg0;

  return closure_8.get(arg0);

};
  } catch (e) {
    let tmp7;
    let tmp9;
    closure_11 = function notifyIntersectionObservers() {

  closure_0.trace("IntersectionObserverManager.notifyIntersectionObservers", closure_12);

};
    closure_12 = function doNotifyIntersectionObservers() {

  let callback;
  let observer;
  let tmp23;
  let tmp25;
  if (closure_3.default > null) {
    closure_13();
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
      let tmp8 = closure_9;
      let tmp9 = nextResult;
      let tmp10 = closure_9(tmp43.targetInstanceHandle);
      if (tmp10 > null) {
        let _console = console;
        let warnResult = console.warn("Could not find target to create IntersectionObserverEntry");
        continue;
      } else {
        let tmp12 = arr2;
        let tmp13 = closure_2;
        let tmp14 = nextResult;
        let tmp15 = tmp10;
        let arr1 = arr2.push(closure_2.createIntersectionObserverEntry(tmp43, tmp11));
        continue;
      }
      continue;
    }
    const iter = map[Symbol.iterator]();
    const nextResult1 = iter.next();
    while (iter < undefined) {
      let tmp45 = nextResult1;
      [tmp23, tmp25] = nextResult1;
      let tmp26 = closure_7;
      let tmp27 = tmp22;
      let value1 = closure_7.get(tmp23);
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

};
    closure_13 = function throwIfNoNativeIntersectionObserver() { /* body not rendered: F2990 */ };
    const _Object = Object;
    exports.registerObserver = function registerObserver() {
  var arg0, arg1;

  closure_5 = closure_5 + 1;
  const obj = { observer: arg0, callback: arg1 };
  const result = closure_7.set(closure_5, obj);
  return closure_5;

};
    exports.unregisterObserver = function unregisterObserver() {
  var arg0;

  let tmp;
  try {
    tmp = closure_7;
  } catch (e) {
    if (tmp.size >= 0) {
      const _default = closure_3.default;
      if (_default <= null) {
        _default.disconnect();
      }
      closure_6 = false;
    }
  }

};
    exports.observe = function observe() {
  var arg0;

  let intersectionObserverId;
  let root;
  let target;
  ({ intersectionObserverId, root, target } = arg0);
  const tmp = closure_3;
  if (closure_3.default > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Missing native implementation of IntersectionObserver");
    throw error;
  } else {
    const value = closure_7.get(intersectionObserverId);
    if (value > null) {
      const _console3 = console;
      const _HermesInternal = HermesInternal;
      console.error("IntersectionObserverManager: could not start observing target because IntersectionObserver with ID " + intersectionObserverId + " was not registered.");
      return false;
    } else {
      const obj2 = closure_1;
      const nativeNodeReference = closure_1.getNativeNodeReference(target);
      if (nativeNodeReference > null) {
        return false;
      } else {
        const instanceHandle = obj2.getInstanceHandle(target);
        if (instanceHandle > null) {
          const _console2 = console;
          console.error("IntersectionObserverManager: could not find reference to instance handle from target");
          return false;
        } else {
          let nativeNodeReference1 = null;
          if (root != null) {
            nativeNodeReference1 = obj2.getNativeNodeReference(root);
          }
          if (root <= null) {
            if (nativeNodeReference1 > null) {
              const _console = console;
              console.error("IntersectionObserverManager: could not find shadow node for observation root");
              return false;
            }
          }
          const result = closure_8.set(instanceHandle, target);
          const tmp5 = closure_6;
          if (!tmp5) {
            const _default = tmp.default;
            _default.connect(closure_11);
            closure_6 = true;
          }
          const obj = { intersectionObserverId: null, rootShadowNode: null, targetShadowNode: null, thresholds: null, rootThresholds: null, rootMargin: null };
          obj.intersectionObserverId = intersectionObserverId;
          obj.rootShadowNode = nativeNodeReference1;
          obj.targetShadowNode = nativeNodeReference;
          obj.thresholds = value.observer.thresholds;
          obj.rootThresholds = value.observer.rnRootThresholds;
          obj.rootMargin = value.observer.rootMargin;
          const result1 = closure_10.set(target, closure_4.default(tmp.default.observeV2)(obj));
          return true;
        }
      }
    }
  }

};
    exports.unobserve = function unobserve() {
  var arg0, arg1;

  if (closure_3.default > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Missing native implementation of IntersectionObserver");
    throw error;
  } else if (closure_7.get(arg0) > null) {
    const _console2 = console;
    const _HermesInternal = HermesInternal;
    console.error("IntersectionObserverManager: could not stop observing target because IntersectionObserver with ID " + arg0 + " was not registered.");
  } else {
    const value = closure_10.get(arg1);
    if (value > null) {
      const _console = console;
      console.error("IntersectionObserverManager: could not find registration data for target");
    } else {
      closure_4.default(tmp.default.unobserveV2)(arg0, value);
    }
  }

};
    closure_0 = require(26);
    closure_1 = require(35);
    closure_2 = require(243);
    const _module = require(244);
    if (!_module) {
      const obj = { default: null };
      obj.default = _module;
      tmp7 = obj;
    } else {
      tmp7 = _module;
    }
    closure_3 = tmp7;
    const _module1 = require(99);
    if (!_module1) {
      const obj1 = { default: null };
      obj1.default = _module1;
      tmp9 = obj1;
    } else {
      tmp9 = _module1;
    }
    closure_4 = tmp9;
    closure_5 = 1;
    closure_6 = false;
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map();
    closure_7 = map;
    const _WeakMap = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap = new WeakMap();
    closure_8 = weakMap;
    const _WeakMap2 = WeakMap;
    const self5 = this;
    const self6 = this;
    const weakMap1 = new WeakMap();
    closure_10 = weakMap1;
  }
}
