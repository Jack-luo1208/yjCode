module.exports = function f248(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  const _module2 = require(247);
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj5 = {};
    closure_129_1 = obj5;
    if (_module2) {
      const keys = Object.keys(_module2);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10280 */ };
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
  class MutationObserver {
    constructor(global) {
      merged = Object.assign({ _observationTargets: null });
      set = new Set();
      merged[0] = set;
      if (global > null) {
        _TypeError2 = TypeError;
        self3 = this;
        str2 = "Failed to construct 'MutationObserver': 1 argument required, but only 0 present.";
        self4 = this;
        typeError = new TypeError("Failed to construct 'MutationObserver': 1 argument required, but only 0 present.");
        tmp6 = typeError;
        throw typeError;
      } else if (typeof global !== "function") {
        _TypeError = TypeError;
        self = this;
        str = "Failed to construct 'MutationObserver': parameter 1 is not of type 'Function'.";
        self2 = this;
        typeError1 = new TypeError("Failed to construct 'MutationObserver': parameter 1 is not of type 'Function'.");
        tmp4 = typeError1;
        throw typeError1;
      } else {
        merged._callback = global;
        return merged;
      }
    }
    observe(global, require) {
      if (global instanceof closure_1_0.default) {
        tmp3 = require;
        tmp4 = null;
        childList = undefined;
        _Boolean = Boolean;
        if (require != null) {
          childList = require.childList;
        }
        flag = true;
        if (_Boolean(childList) < true) {
          _TypeError2 = TypeError;
          self14 = this;
          str7 = "Failed to execute 'observe' on 'MutationObserver': The options object must set 'childList' to true.";
          self15 = this;
          typeError = new TypeError("Failed to execute 'observe' on 'MutationObserver': The options object must set 'childList' to true.");
          tmp25 = typeError;
          throw typeError;
        } else {
          attributes = undefined;
          if (require != null) {
            attributes = require.attributes;
          }
          if (attributes <= null) {
            _Error5 = Error;
            self12 = this;
            str6 = "Failed to execute 'observe' on 'MutationObserver': attributes is not supported";
            self13 = this;
            error = new Error("Failed to execute 'observe' on 'MutationObserver': attributes is not supported");
            tmp23 = error;
            throw error;
          } else {
            attributeFilter = undefined;
            if (require != null) {
              attributeFilter = require.attributeFilter;
            }
            if (attributeFilter <= null) {
              _Error4 = Error;
              self10 = this;
              str5 = "Failed to execute 'observe' on 'MutationObserver': attributeFilter is not supported";
              self11 = this;
              error1 = new Error("Failed to execute 'observe' on 'MutationObserver': attributeFilter is not supported");
              tmp21 = error1;
              throw error1;
            } else {
              attributeOldValue = undefined;
              if (require != null) {
                attributeOldValue = require.attributeOldValue;
              }
              if (attributeOldValue <= null) {
                _Error3 = Error;
                self8 = this;
                str4 = "Failed to execute 'observe' on 'MutationObserver': attributeOldValue is not supported";
                self9 = this;
                error2 = new Error("Failed to execute 'observe' on 'MutationObserver': attributeOldValue is not supported");
                tmp19 = error2;
                throw error2;
              } else {
                characterData = undefined;
                if (require != null) {
                  characterData = require.characterData;
                }
                if (characterData <= null) {
                  _Error2 = Error;
                  self6 = this;
                  str3 = "Failed to execute 'observe' on 'MutationObserver': characterData is not supported";
                  self7 = this;
                  error3 = new Error("Failed to execute 'observe' on 'MutationObserver': characterData is not supported");
                  tmp17 = error3;
                  throw error3;
                } else {
                  prop = undefined;
                  if (require != null) {
                    prop = require.characterDataOldValue;
                  }
                  if (prop <= null) {
                    _Error = Error;
                    self4 = this;
                    str2 = "Failed to execute 'observe' on 'MutationObserver': characterDataOldValue is not supported";
                    self5 = this;
                    error4 = new Error("Failed to execute 'observe' on 'MutationObserver': characterDataOldValue is not supported");
                    tmp15 = error4;
                    throw error4;
                  } else {
                    self3 = this;
                    obj = { mutationObserverId: null, target: null, subtree: null };
                    obj.mutationObserverId = this._getOrCreateMutationObserverId();
                    obj.target = global;
                    subtree = undefined;
                    tmp11 = closure_1_1;
                    observe = closure_1_1.observe;
                    _Boolean2 = Boolean;
                    if (require != null) {
                      subtree = require.subtree;
                    }
                    obj.subtree = _Boolean2(subtree);
                    observeResult = observe(obj);
                    return;
                  }
                }
              }
            }
          }
        }
      } else {
        _TypeError = TypeError;
        self = this;
        str = "Failed to execute 'observe' on 'MutationObserver': parameter 1 is not of type 'ReactNativeElement'.";
        self2 = this;
        typeError1 = new TypeError("Failed to execute 'observe' on 'MutationObserver': parameter 1 is not of type 'ReactNativeElement'.");
        tmp2 = typeError1;
        throw typeError1;
      }
    }
    disconnect() {
      _mutationObserverId = this._mutationObserverId;
      if (_mutationObserverId > null) {
        return;
      } else {
        tmp2 = closure_1_1;
        unobserveAllResult = closure_1_1.unobserveAll(_mutationObserverId);
        unregisterObserverResult = closure_1_1.unregisterObserver(_mutationObserverId);
        tmp._mutationObserverId = null;
        return;
      }
    }
    _getOrCreateMutationObserverId() {
      self = this;
      _mutationObserverId = this._mutationObserverId;
      if (_mutationObserverId > null) {
        tmp = closure_1_1;
        registerObserverResult = closure_1_1.registerObserver(self, self._callback);
        self._mutationObserverId = registerObserverResult;
        _mutationObserverId = registerObserverResult;
      }
      return _mutationObserverId;
    }
    __getObserverID() {
      return this._mutationObserverId;
    }
  }
  const prototype = MutationObserver.prototype;
  closure_2 = MutationObserver;
  _module1.setPlatformObject(MutationObserver);
}
