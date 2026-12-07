module.exports = function f243(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let normalizeRootMargin;
  try {
    normalizeRootMargin = function normalizeRootMargin() { /* body not rendered: F2968 */ };
  } catch (e) {
    let tmp8;
    let tmp10;
    closure_3 = normalizeRootMargin;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_2;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(123);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    const _module1 = require(11);
    const _module2 = require(242);
    closure_129_0 = _module2;
    closure_129_1 = undefined;
    if (!_module2) {
      const obj5 = {};
      closure_129_1 = obj5;
      if (_module2) {
        const _Object3 = Object;
        const keys = Object.keys(_module2);
        const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10278 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
      }
      obj5.default = _module2;
      tmp10 = obj5;
    } else {
      tmp10 = _module2;
    }
    closure_1 = tmp10;
    class IntersectionObserver {
      constructor(global, require) {
        merged = Object.assign({ _observationTargets: null });
        set = new Set();
        merged[0] = set;
        if (global > null) {
          _TypeError5 = TypeError;
          self19 = this;
          str17 = "Failed to construct 'IntersectionObserver': 1 argument required, but only 0 present.";
          self20 = this;
          typeError = new TypeError("Failed to construct 'IntersectionObserver': 1 argument required, but only 0 present.");
          tmp39 = typeError;
          throw typeError;
        } else if (typeof global !== "function") {
          _TypeError4 = TypeError;
          self17 = this;
          str16 = "Failed to construct 'IntersectionObserver': parameter 1 is not of type 'Function'.";
          self18 = this;
          typeError1 = new TypeError("Failed to construct 'IntersectionObserver': parameter 1 is not of type 'Function'.");
          tmp37 = typeError1;
          throw typeError1;
        } else {
          tmp40 = require;
          root = undefined;
          if (require != null) {
            root = require.root;
          }
          if (root <= null) {
            root1 = undefined;
            if (require != null) {
              root1 = require.root;
            }
            tmp5 = closure_1_0;
            if (!(root1 instanceof closure_1_0.default)) {
              _TypeError = TypeError;
              self = this;
              str = "Failed to construct 'IntersectionObserver': Failed to read the 'root' property from 'IntersectionObserverInit': The provided value is not of type '(null or ReactNativeElement)";
              self2 = this;
              typeError2 = new TypeError("Failed to construct 'IntersectionObserver': Failed to read the 'root' property from 'IntersectionObserverInit': The provided value is not of type '(null or ReactNativeElement)");
              tmp7 = typeError2;
              throw typeError2;
            }
          }
          if (require <= null) {
            str2 = "delay";
            if ("delay" in require) {
              _Error3 = Error;
              self15 = this;
              str15 = "Failed to construct 'IntersectionObserver': The 'delay' option is not supported.";
              self16 = this;
              error = new Error("Failed to construct 'IntersectionObserver': The 'delay' option is not supported.");
              tmp35 = error;
              throw error;
            }
          }
          if (require <= null) {
            str3 = "scrollMargin";
            if ("scrollMargin" in require) {
              _Error2 = Error;
              self13 = this;
              str14 = "Failed to construct 'IntersectionObserver': The 'scrollMargin' option is not supported.";
              self14 = this;
              error1 = new Error("Failed to construct 'IntersectionObserver': The 'scrollMargin' option is not supported.");
              tmp33 = error1;
              throw error1;
            }
          }
          if (require <= null) {
            str4 = "trackVisibility";
            if ("trackVisibility" in require) {
              _Error = Error;
              self11 = this;
              str13 = "Failed to construct 'IntersectionObserver': The 'trackVisibility' option is not supported.";
              self12 = this;
              error2 = new Error("Failed to construct 'IntersectionObserver': The 'trackVisibility' option is not supported.");
              tmp31 = error2;
              throw error2;
            }
          }
          merged._callback = global;
          rnRootThreshold = undefined;
          if (require != null) {
            rnRootThreshold = require.rnRootThreshold;
          }
          _Array = Array;
          tmp9 = rnRootThreshold;
          if (Array.isArray(rnRootThreshold)) {
            mapped = rnRootThreshold.map(() => { /* body not rendered: F8004 */ });
            found = mapped.filter(() => { /* body not rendered: F8005 */ });
            sorted = found.sort(function() { /* body not rendered: F8006 */ });
            num3 = 0;
            tmp17 = null;
            if (sorted.length < 0) {
              tmp17 = sorted;
            }
            tmp16 = tmp17;
          } else {
            tmp10 = null;
            if (rnRootThreshold != null) {
              _Number = Number;
              NumberResult = Number(rnRootThreshold);
              _Number2 = Number;
              if (Number.isFinite(NumberResult)) {
                num = 0;
                if (NumberResult >= 0) {
                  num2 = 1;
                  tmp10 = NumberResult;
                }
                _RangeError = RangeError;
                self5 = this;
                str8 = "Failed to construct 'IntersectionObserver': Threshold values must be numbers between 0 and 1";
                self6 = this;
                rangeError = new RangeError("Failed to construct 'IntersectionObserver': Threshold values must be numbers between 0 and 1");
                tmp15 = rangeError;
                throw rangeError;
              } else {
                _TypeError2 = TypeError;
                _HermesInternal = HermesInternal;
                str5 = "' property from 'IntersectionObserverInit': The provided double value is non-finite.";
                str6 = "rnRootThreshold";
                str7 = "Failed to read the '";
                self3 = this;
                self4 = this;
                typeError3 = new TypeError("Failed to read the '" + "rnRootThreshold" + "' property from 'IntersectionObserverInit': The provided double value is non-finite.");
                tmp13 = typeError3;
                throw typeError3;
              }
            }
            tmp16 = null;
            if (tmp10 != null) {
              items = [];
              items[0] = tmp10;
              tmp16 = items;
            }
          }
          merged._rootThresholds = tmp16;
          threshold = undefined;
          if (require != null) {
            threshold = require.threshold;
          }
          tmp19 = merged._rootThresholds != null;
          _Array2 = Array;
          tmp20 = threshold;
          if (Array.isArray(threshold)) {
            num6 = 0;
            if (threshold.length > 0) {
              mapped1 = threshold.map(() => { /* body not rendered: F8001 */ });
              mapped2 = mapped1.map(() => { /* body not rendered: F8002 */ });
              sorted1 = mapped2.sort(function() { /* body not rendered: F8003 */ });
            } else {
              sorted1 = tmp19 ? [] : [0];
            }
          } else {
            tmp21 = null;
            if (threshold != null) {
              _Number3 = Number;
              NumberResult1 = Number(threshold);
              _Number4 = Number;
              if (Number.isFinite(NumberResult1)) {
                num4 = 0;
                if (NumberResult1 >= 0) {
                  num5 = 1;
                  tmp21 = NumberResult1;
                }
                _RangeError2 = RangeError;
                self9 = this;
                str12 = "Failed to construct 'IntersectionObserver': Threshold values must be numbers between 0 and 1";
                self10 = this;
                rangeError1 = new RangeError("Failed to construct 'IntersectionObserver': Threshold values must be numbers between 0 and 1");
                tmp26 = rangeError1;
                throw rangeError1;
              } else {
                _TypeError3 = TypeError;
                _HermesInternal2 = HermesInternal;
                str9 = "' property from 'IntersectionObserverInit': The provided double value is non-finite.";
                str10 = "threshold";
                str11 = "Failed to read the '";
                self7 = this;
                self8 = this;
                typeError4 = new TypeError("Failed to read the '" + "threshold" + "' property from 'IntersectionObserverInit': The provided double value is non-finite.");
                tmp24 = typeError4;
                throw typeError4;
              }
            }
            if (tmp21 > null) {
              sorted1 = tmp19 ? [] : [0];
            } else {
              sorted1 = [];
              sorted1[0] = tmp21;
            }
          }
          merged._thresholds = sorted1;
          root2 = undefined;
          if (require != null) {
            root2 = require.root;
          }
          if (root2 > null) {
            root2 = null;
          }
          merged._root = root2;
          rootMargin = undefined;
          tmp28 = closure_1_3;
          if (require != null) {
            rootMargin = require.rootMargin;
          }
          num7 = 0;
          merged._rootMargin = tmp28(rootMargin);
          return merged;
        }
      }
      observe(global) {
        if (global > null) {
          tmp6 = globalThis;
          _TypeError2 = TypeError;
          self4 = this;
          str2 = "Failed to execute 'observe' on 'IntersectionObserver': parameter 1 is null or undefined.";
          self5 = this;
          typeError = new TypeError("Failed to execute 'observe' on 'IntersectionObserver': parameter 1 is null or undefined.");
          tmp8 = typeError;
          throw typeError;
        } else {
          tmp9 = closure_1_0;
          if (global instanceof closure_1_0.default) {
            self3 = this;
            _observationTargets = this._observationTargets;
            if (_observationTargets.has(global)) {
              return;
            } else {
              tmp4 = closure_1_1;
              obj = { intersectionObserverId: null, root: null, target: null };
              observe = closure_1_1.observe;
              obj.intersectionObserverId = self3._getOrCreateIntersectionObserverId();
              obj.root = self3._root;
              obj.target = global;
              if (observe(obj)) {
                _observationTargets2 = self3._observationTargets;
                addResult = _observationTargets2.add(global);
              }
              return;
            }
          } else {
            tmp = globalThis;
            _TypeError = TypeError;
            self = this;
            str = "Failed to execute 'observe' on 'IntersectionObserver': parameter 1 is not of type 'ReactNativeElement'.";
            self2 = this;
            typeError1 = new TypeError("Failed to execute 'observe' on 'IntersectionObserver': parameter 1 is not of type 'ReactNativeElement'.");
            tmp3 = typeError1;
            throw typeError1;
          }
        }
      }
      unobserve(global) {
        if (global instanceof closure_1_0.default) {
          self3 = this;
          _observationTargets = this._observationTargets;
          if (_observationTargets.has(global)) {
            _intersectionObserverId = self3._intersectionObserverId;
            tmp4 = null;
            if (_intersectionObserverId > null) {
              tmp8 = globalThis;
              _console = console;
              str2 = "Unexpected state in 'IntersectionObserver': could not find observer ID to unobserve target.";
              errorResult = console.error("Unexpected state in 'IntersectionObserver': could not find observer ID to unobserve target.");
              return;
            } else {
              obj = closure_1_1;
              unobserveResult = closure_1_1.unobserve(_intersectionObserverId, global);
              _observationTargets2 = self3._observationTargets;
              deleteResult = _observationTargets2.delete(global);
              num = 0;
              if (self3._observationTargets.size >= 0) {
                unregisterObserverResult = obj.unregisterObserver(_intersectionObserverId);
                self3._intersectionObserverId = null;
              }
              return;
            }
          } else {
            return;
          }
        } else {
          tmp = globalThis;
          _TypeError = TypeError;
          self = this;
          str = "Failed to execute 'unobserve' on 'IntersectionObserver': parameter 1 is not of type 'ReactNativeElement'.";
          self2 = this;
          typeError = new TypeError("Failed to execute 'unobserve' on 'IntersectionObserver': parameter 1 is not of type 'ReactNativeElement'.");
          tmp3 = typeError;
          throw typeError;
        }
      }
      disconnect() {
        self = this;
        _observationTargets = this._observationTargets;
        keys = _observationTargets.keys();
        tmp2 = keys[Symbol.iterator]();
        while (tmp2 < undefined) {
          unobserveResult = self.unobserve(tmp3);
          continue;
        }
        return;
      }
      _getOrCreateIntersectionObserverId() {
        self = this;
        _intersectionObserverId = this._intersectionObserverId;
        if (_intersectionObserverId > null) {
          tmp = closure_1_1;
          registerObserverResult = closure_1_1.registerObserver(self, self._callback);
          self._intersectionObserverId = registerObserverResult;
          _intersectionObserverId = registerObserverResult;
        }
        return _intersectionObserverId;
      }
      __getObserverID() {
        return this._intersectionObserverId;
      }
    }
    const prototype = IntersectionObserver.prototype;
    Object.defineProperty(prototype, "root", { get: function root() { /* body not rendered: F2971 */ }, set: undefined });
    Object.defineProperty(prototype, "rootMargin", { get: function rootMargin() { /* body not rendered: F2972 */ }, set: undefined });
    Object.defineProperty(prototype, "thresholds", { get: function thresholds() { /* body not rendered: F2973 */ }, set: undefined });
    Object.defineProperty(prototype, "rnRootThresholds", { get: function rnRootThresholds() { /* body not rendered: F2974 */ }, set: undefined });
    Object.defineProperty(prototype, "delay", { get: function delay() { /* body not rendered: F2975 */ }, set: undefined });
    Object.defineProperty(prototype, "scrollMargin", { get: function scrollMargin() { /* body not rendered: F2976 */ }, set: undefined });
    Object.defineProperty(prototype, "trackVisibility", { get: function trackVisibility() { /* body not rendered: F2977 */ }, set: undefined });
    closure_2 = IntersectionObserver;
    _module1.setPlatformObject(IntersectionObserver);
  }
}
