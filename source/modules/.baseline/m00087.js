module.exports = function f89(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F1831 */ };
    Object.defineProperty(exports, "default", obj);
    closure_1 = _registry;
    class EventEmitter {
      constructor() {
        obj = Object.create(new.target.prototype);
        tmp2 = closure_1_1;
        if (closure_1_1 in obj) {
          str = "Cannot initialize private field twice.";
          merged = Object.assign();
          return;
        } else {
          obj[undefined] = tmp2;
          tmp3 = globalThis;
          _Object = Object;
          tmp4 = null;
          obj[tmp2] = Object.create(null);
          return obj;
        }
      }
      addListener(global, require, importDefault) {
        if (typeof require !== "function") {
          tmp6 = globalThis;
          _TypeError = TypeError;
          self3 = this;
          str = "EventEmitter.addListener(...): 2nd argument must be a function.";
          self4 = this;
          typeError = new TypeError("EventEmitter.addListener(...): 2nd argument must be a function.");
          tmp8 = typeError;
          throw typeError;
        } else {
          self5 = this;
          tmp9 = global;
          tmp10 = closure_1_1;
          tmp11 = this[closure_1_1];
          obj = tmp11[global];
          tmp12 = null;
          if (obj > null) {
            tmp = globalThis;
            _Set = Set;
            self = this;
            self2 = this;
            set = new Set();
            tmp3 = set;
            tmp11[global] = set;
            obj = set;
          }
          tmp4 = importDefault;
          closure_129_0 = obj;
          obj1 = { context: null, listener: null, remove: null };
          obj1.context = importDefault;
          obj1.listener = require;
          obj1.remove = function remove() { /* body not rendered: F7755 */ };
          closure_129_1 = obj1;
          addResult = obj.add(obj1);
          return obj1;
        }
      }
      emit(global) {
        tmp2 = this[closure_1_1][global];
        if (tmp2 <= null) {
          tmp3 = globalThis;
          _Array = Array;
          arr = Array.from(tmp2);
          tmp5 = arr;
          iter = arr[Symbol.iterator]();
          tmp6 = arr;
          nextResult = iter.next();
          tmp8 = iter;
          while (iter < undefined) {
            listener = nextResult.listener;
            applyResult = listener.apply(nextResult.context, tmp);
            continue;
          }
        }
        return;
      }
      removeAllListeners(global) {
        self = this;
        if (global > null) {
          tmp3 = closure_1_1;
          tmp4 = globalThis;
          _Object = Object;
          self[closure_1_1] = Object.create(null);
        } else {
          tmp2 = closure_1_1;
          delete self[closure_1_1][tmp];
        }
        return;
      }
      listenerCount(global) {
        tmp = this[closure_1_1][global];
        num = 0;
        if (tmp != null) {
          num = tmp.size;
        }
        return num;
      }
    }
    const prototype = EventEmitter.prototype;
    closure_0 = EventEmitter;
  }
}
