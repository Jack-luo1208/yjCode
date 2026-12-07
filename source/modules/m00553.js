module.exports = function f555(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const _Object = Object;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  _Object.defineProperty(exports, "LegacyEventEmitter", obj);
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(300);
  closure_2 = "@@nativeEmitterSubscription@@";
  class LegacyEventEmitter {
    constructor(global) {
      merged = Object.assign({ _listenerCount: 0 });
      if (global.__expo_module_name__) {
        tmp6 = global;
        return global;
      } else {
        merged._nativeModule = global;
        tmp2 = closure_1_1;
        self = this;
        self2 = this;
        tmp3 = global;
        nativeEventEmitter = new closure_1_1.NativeEventEmitter(global);
        tmp5 = nativeEventEmitter;
        merged._eventEmitter = nativeEventEmitter;
        return merged;
      }
    }
    addListener(global, require) {
      self = this;
      closure_129_1 = this;
      if (!this._listenerCount) {
        if (self._nativeModule.startObserving) {
          _nativeModule = self._nativeModule;
          startObservingResult = _nativeModule.startObserving();
        }
      }
      self._listenerCount = self._listenerCount + 1;
      _eventEmitter = self._eventEmitter;
      obj = { [closure_1_2]: _eventEmitter.addListener(global, require), remove() {

  closure_1.removeSubscription(closure_0);

} };
      closure_129_0 = obj;
      return obj;
    }
    removeAllListeners(global) {
      self = this;
      _eventEmitter = this._eventEmitter;
      if (this._eventEmitter.listenerCount) {
        length = _eventEmitter.listenerCount(global);
      } else {
        length = _eventEmitter.listeners(global).length;
      }
      _eventEmitter2 = self._eventEmitter;
      removeAllListenersResult = _eventEmitter2.removeAllListeners(global);
      self._listenerCount = self._listenerCount - length;
      defaultResult = closure_1_0.default(self._listenerCount >= 0, "EventEmitter must have a non-negative number of listeners");
      if (!self._listenerCount) {
        if (self._nativeModule.stopObserving) {
          _nativeModule = self._nativeModule;
          stopObservingResult = _nativeModule.stopObserving();
        }
      }
      return;
    }
    removeSubscription(global) {
      tmp3 = global[closure_1_2];
      if (tmp3) {
        str = "remove";
        if ("remove" in tmp3) {
          remove = tmp3.remove;
          tmp4 = null;
          if (remove <= null) {
            removeResult = remove();
          }
        }
        self = this;
        this._listenerCount = this._listenerCount - 1;
        delete tmp[tmp2];
        global.remove = function remove() { /* body not rendered: F8536 */ };
        if (!this._listenerCount) {
          if (self._nativeModule.stopObserving) {
            _nativeModule = self._nativeModule;
            stopObservingResult = _nativeModule.stopObserving();
          }
        }
        return;
      } else {
        return;
      }
    }
    emit(global) {
      _eventEmitter = this._eventEmitter;
      emit = _eventEmitter.emit;
      items = [];
      items[0] = global;
      applyArgumentsResult = HermesBuiltin.applyArguments(HermesBuiltin.apply(1), 1);
      applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items, _eventEmitter);
      return;
    }
  }
  const prototype = LegacyEventEmitter.prototype;
  closure_3 = LegacyEventEmitter;
}
