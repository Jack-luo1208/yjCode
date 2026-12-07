module.exports = function f906(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F6277 */ };
    Object.defineProperty(exports, "LoaderSuspenseStore", obj);
    class LoaderSuspenseStore {
      constructor() {
        merged = Object.assign({ entries: null, reclaim: null });
        map = new Map();
        merged[0] = map;
        set = new Set();
        merged[1] = set;
        return merged;
      }
      get(global) {
        entries = this.entries;
        return entries.get(global);
      }
      set(global, require) {
        reclaim = this.reclaim;
        deleteResult = reclaim.delete(global);
        entries = this.entries;
        result = entries.set(global, require);
        return;
      }
      seed(global, require) {
        self = this;
        entries = this.entries;
        if (!entries.has(global)) {
          tmp = require;
          obj = { data: null };
          obj.data = require;
          result = self.set(global, obj);
        }
        return;
      }
      clear(global) {
        reclaim = this.reclaim;
        deleteResult = reclaim.delete(global);
        entries = this.entries;
        deleteResult1 = entries.delete(global);
        return;
      }
      dispose(global) {
        reclaim = this.reclaim;
        addResult = reclaim.add(global);
        return;
      }
      teardown(global) {
        try {
          tmp = global;
          self = this;
          _delete = this.reclaim.delete;
        } catch (e) {
          if (!_delete(global)) {
          } else {
            entries = self.entries;
            deleteResult = entries.delete(global);
          }
          return;
        }
        return;
      }
      retain(global) {
        self = this;
        entries = this.entries;
        keys = entries.keys();
        iter = keys[Symbol.iterator]();
        nextResult = iter.next();
        while (iter < undefined) {
          tmp3 = nextResult;
          if (!global.has(nextResult)) {
            tmp4 = nextResult;
            clearResult = self.clear(tmp3);
          }
          continue;
        }
        return;
      }
      reset() {
        entries = this.entries;
        clearResult = entries.clear();
        reclaim = this.reclaim;
        clearResult1 = reclaim.clear();
        return;
      }
    }
    const prototype = LoaderSuspenseStore.prototype;
    closure_0 = LoaderSuspenseStore;
  }
}
