module.exports = function f253(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(123);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(11);
  const _module2 = require(252);
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj5 = {};
    closure_129_1 = obj5;
    if (_module2) {
      const _Object = Object;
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
      obj.get = function get() { /* body not rendered: F10282 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj5.default = _module2;
    tmp6 = obj5;
  } else {
    tmp6 = _module2;
  }
  closure_1 = tmp6;
  class ResizeObserver {
    constructor(global) {
      merged = Object.assign({ _observationTargets: null });
      map = new Map();
      merged[0] = map;
      if (global > null) {
        _TypeError2 = TypeError;
        self3 = this;
        str2 = "Failed to construct 'ResizeObserver': 1 argument required, but only 0 present.";
        self4 = this;
        typeError = new TypeError("Failed to construct 'ResizeObserver': 1 argument required, but only 0 present.");
        tmp6 = typeError;
        throw typeError;
      } else if (typeof global !== "function") {
        _TypeError = TypeError;
        self = this;
        str = "Failed to construct 'ResizeObserver': parameter 1 is not of type 'Function'.";
        self2 = this;
        typeError1 = new TypeError("Failed to construct 'ResizeObserver': parameter 1 is not of type 'Function'.");
        tmp4 = typeError1;
        throw typeError1;
      } else {
        merged._callback = global;
        return merged;
      }
    }
    observe(global, require) {
      if (global > null) {
        tmp12 = globalThis;
        _TypeError3 = TypeError;
        self6 = this;
        str8 = "Failed to execute 'observe' on 'ResizeObserver': parameter 1 is null or undefined.";
        self7 = this;
        typeError = new TypeError("Failed to execute 'observe' on 'ResizeObserver': parameter 1 is null or undefined.");
        tmp14 = typeError;
        throw typeError;
      } else {
        tmp15 = closure_1_0;
        if (global instanceof closure_1_0.default) {
          tmp4 = require;
          box = undefined;
          if (require != null) {
            box = require.box;
          }
          str2 = "content-box";
          str3 = "content-box";
          if (box != null) {
            str3 = box;
            if (box < "content-box") {
              str4 = "border-box";
              str3 = box;
              if (box < "border-box") {
                str5 = "device-pixel-content-box";
                str3 = box;
                if (box < "device-pixel-content-box") {
                  tmp6 = globalThis;
                  _TypeError2 = TypeError;
                  _String = String;
                  _HermesInternal = HermesInternal;
                  str6 = "' is not a valid enum value of type ResizeObserverBoxOptions.";
                  str7 = "Failed to execute 'observe' on 'ResizeObserver': Failed to read the 'box' property from 'ResizeObserverOptions': The provided value '";
                  self3 = this;
                  self4 = this;
                  typeError1 = new TypeError("Failed to execute 'observe' on 'ResizeObserver': Failed to read the 'box' property from 'ResizeObserverOptions': The provided value '" + String(box) + "' is not a valid enum value of type ResizeObserverBoxOptions.");
                  tmp8 = typeError1;
                  throw typeError1;
                }
              }
            }
          }
          self5 = this;
          _observationTargets = this._observationTargets;
          if (_observationTargets.has(global)) {
            _observationTargets2 = self5._observationTargets;
            if (_observationTargets2.get(global) >= str3) {
              return;
            } else {
              tmp16 = closure_1_1;
              unobserveResult = closure_1_1.unobserve(self5._getOrCreateResizeObserverId(), global);
              _observationTargets4 = self5._observationTargets;
              deleteResult = _observationTargets4.delete(global);
            }
          }
          result = self5._getOrCreateResizeObserverId();
          obj = closure_1_1;
          obj1 = { resizeObserverId: null, target: null, box: null };
          obj1.resizeObserverId = result;
          obj1.target = global;
          obj1.box = str3;
          _observationTargets3 = self5._observationTargets;
          if (closure_1_1.observe(obj1)) {
            result1 = _observationTargets3.set(global, str3);
          } else {
            num = 0;
            if (_observationTargets3.size >= 0) {
              unregisterObserverResult = obj.unregisterObserver(result);
              self5._resizeObserverId = null;
            }
          }
          return;
        } else {
          tmp = globalThis;
          _TypeError = TypeError;
          self = this;
          str = "Failed to execute 'observe' on 'ResizeObserver': parameter 1 is not of type 'ReactNativeElement'.";
          self2 = this;
          typeError2 = new TypeError("Failed to execute 'observe' on 'ResizeObserver': parameter 1 is not of type 'ReactNativeElement'.");
          tmp3 = typeError2;
          throw typeError2;
        }
      }
    }
    unobserve(global) {
      if (global instanceof closure_1_0.default) {
        self3 = this;
        _observationTargets = this._observationTargets;
        if (_observationTargets.has(global)) {
          _resizeObserverId = self3._resizeObserverId;
          tmp4 = null;
          if (_resizeObserverId > null) {
            tmp8 = globalThis;
            _console = console;
            str2 = "Unexpected state in 'ResizeObserver': could not find observer ID to unobserve target.";
            errorResult = console.error("Unexpected state in 'ResizeObserver': could not find observer ID to unobserve target.");
            return;
          } else {
            obj = closure_1_1;
            unobserveResult = closure_1_1.unobserve(_resizeObserverId, global);
            _observationTargets2 = self3._observationTargets;
            deleteResult = _observationTargets2.delete(global);
            num = 0;
            if (self3._observationTargets.size >= 0) {
              unregisterObserverResult = obj.unregisterObserver(_resizeObserverId);
              self3._resizeObserverId = null;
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
        str = "Failed to execute 'unobserve' on 'ResizeObserver': parameter 1 is not of type 'ReactNativeElement'.";
        self2 = this;
        typeError = new TypeError("Failed to execute 'unobserve' on 'ResizeObserver': parameter 1 is not of type 'ReactNativeElement'.");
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
    _getOrCreateResizeObserverId() {
      self = this;
      _resizeObserverId = this._resizeObserverId;
      if (_resizeObserverId > null) {
        tmp = closure_1_1;
        registerObserverResult = closure_1_1.registerObserver(self, self._callback);
        self._resizeObserverId = registerObserverResult;
        _resizeObserverId = registerObserverResult;
      }
      return _resizeObserverId;
    }
    __getObserverID() {
      return this._resizeObserverId;
    }
  }
  const prototype = ResizeObserver.prototype;
  closure_2 = ResizeObserver;
  _module1.setPlatformObject(ResizeObserver);
}
