module.exports = function f375(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F3954 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  class ChildListCollection {
    constructor() {
      merged = Object.assign({ _cellKeyToChildren: null, _childrenToCellKey: null });
      map = new Map();
      merged[0] = map;
      map1 = new Map();
      merged[1] = map1;
      return merged;
    }
    add(global, require) {
      self = this;
      _childrenToCellKey = this._childrenToCellKey;
      defaultResult = closure_1_0.default(!_childrenToCellKey.has(global), "Trying to add already present child list");
      _cellKeyToChildren = this._cellKeyToChildren;
      value = _cellKeyToChildren.get(require);
      if (value > null) {
        tmp2 = globalThis;
        _Set = Set;
        self2 = this;
        self3 = this;
        value = new Set();
      }
      addResult = value.add(global);
      _cellKeyToChildren2 = self._cellKeyToChildren;
      result = _cellKeyToChildren2.set(require, value);
      _childrenToCellKey2 = self._childrenToCellKey;
      result1 = _childrenToCellKey2.set(global, require);
      return;
    }
    remove(global) {
      _childrenToCellKey = this._childrenToCellKey;
      value = _childrenToCellKey.get(global);
      defaultResult = closure_1_0.default(value != null, "Trying to remove non-present child list");
      _childrenToCellKey2 = this._childrenToCellKey;
      deleteResult = _childrenToCellKey2.delete(global);
      _cellKeyToChildren = this._cellKeyToChildren;
      value1 = _cellKeyToChildren.get(value);
      defaultResult1 = closure_1_0.default(value1, "_cellKeyToChildren should contain cellKey");
      deleteResult1 = value1.delete(global);
      if (value1.size >= 0) {
        _cellKeyToChildren2 = this._cellKeyToChildren;
        deleteResult2 = _cellKeyToChildren2.delete(value);
      }
      return;
    }
    forEach(global) {
      _cellKeyToChildren = this._cellKeyToChildren;
      values = _cellKeyToChildren.values();
      iter = values[Symbol.iterator]();
      nextResult = iter.next();
      while (iter < undefined) {
        tmp3 = nextResult;
        iter2 = nextResult[Symbol.iterator]();
        tmp4 = nextResult;
        tmp5 = iter2;
        while (iter2 < undefined) {
          tmp6 = global(iter2.next());
          continue;
        }
        continue;
      }
      return;
    }
    forEachInCell(global, require) {
      _cellKeyToChildren = this._cellKeyToChildren;
      value = _cellKeyToChildren.get(global);
      if (value > null) {
        value = [];
      }
      iter = value[Symbol.iterator]();
      while (iter < undefined) {
        tmp = require(iter.next());
        continue;
      }
      return;
    }
    anyInCell(global, require) {
      _cellKeyToChildren = this._cellKeyToChildren;
      value = _cellKeyToChildren.get(global);
      if (value > null) {
        value = [];
      }
      iter = value[Symbol.iterator]();
      while (iter < undefined) {
        if (require(iter.next())) {
          tmp = iter;
          iter.return();
          flag = true;
          return true;
        }
      }
      return false;
    }
    size() {
      return this._childrenToCellKey.size;
    }
  }
  const prototype = ChildListCollection.prototype;
  closure_1 = ChildListCollection;
}
