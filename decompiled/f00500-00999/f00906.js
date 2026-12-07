function f906(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(arg5, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F6277 */ };
    Object.defineProperty(arg5, "LoaderSuspenseStore", obj);
    class LoaderSuspenseStore {
      constructor() {
        merged = Object.assign({ entries: null, reclaim: null });
        map = new Map();
        merged[0] = map;
        set = new Set();
        merged[1] = set;
        return merged;
      }
      get(arg0) {
        entries = this.entries;
        return entries.get(arg0);
      }
      set(arg0, arg1) {
        reclaim = this.reclaim;
        deleteResult = reclaim.delete(arg0);
        entries = this.entries;
        result = entries.set(arg0, arg1);
        return;
      }
      seed(arg0, arg1) {
        self = this;
        entries = this.entries;
        if (!entries.has(arg0)) {
          tmp = arg1;
          obj = { data: null };
          obj.data = arg1;
          result = self.set(arg0, obj);
        }
        return;
      }
      clear(arg0) {
        reclaim = this.reclaim;
        deleteResult = reclaim.delete(arg0);
        entries = this.entries;
        deleteResult1 = entries.delete(arg0);
        return;
      }
      dispose(arg0) {
        reclaim = this.reclaim;
        addResult = reclaim.add(arg0);
        return;
      }
      teardown(arg0) {
        try {
          tmp = arg0;
          self = this;
          _delete = this.reclaim.delete;
        } catch (e) {
          if (!_delete(arg0)) {
          } else {
            entries = self.entries;
            deleteResult = entries.delete(arg0);
          }
          return;
        }
        return;
      }
      retain(arg0) {
        self = this;
        entries = this.entries;
        keys = entries.keys();
        iter = keys[Symbol.iterator]();
        nextResult = iter.next();
        while (iter < undefined) {
          tmp3 = nextResult;
          if (!arg0.has(nextResult)) {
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
