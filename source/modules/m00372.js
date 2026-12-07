module.exports = function f374(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "CellRenderMask", obj);
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  class CellRenderMask {
    constructor(global) {
      obj1 = Object.create(new.target.prototype);
      defaultResult = closure_1_0.default(global >= 0, "CellRenderMask must contain a non-negative number os cells");
      obj1._numCells = global;
      if (global >= 0) {
        obj1._regions = [];
      } else {
        obj = { first: 0, last: null, isSpacer: true };
        num = 1;
        obj.last = global - 1;
        items = [];
        items[0] = obj;
        obj1._regions = items;
      }
      return obj1;
    }
    enumerateRegions() {
      return this._regions;
    }
    addCells(global) {
      self = this;
      tmp2 = global.first >= 0;
      _default = closure_1_0.default;
      if (tmp2) {
        tmp2 = global.first < self._numCells;
      }
      if (tmp2) {
        num = -1;
        tmp2 = global.last >= -1;
      }
      if (tmp2) {
        tmp2 = global.last < self._numCells;
      }
      if (tmp2) {
        num2 = 1;
        tmp2 = global.last >= global.first - 1;
      }
      _defaultResult = _default(tmp2, "CellRenderMask.addCells called with invalid cell range");
      if (global.last < global.first) {
        return;
      } else {
        _findRegionResult = self._findRegion(global.first);
        tmp29 = _findRegionResult;
        [tmp4, tmp5] = _findRegionResult;
        _findRegionResult1 = self._findRegion(global.last);
        tmp7 = _findRegionResult1;
        [tmp8, tmp9] = _findRegionResult1;
        if (tmp5 >= tmp9) {
          if (!tmp4.isSpacer) {
            return;
          }
        }
        items = [];
        obj = {};
        tmp10 = obj;
        tmp11 = global;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
        flag = false;
        obj.isSpacer = false;
        if (tmp4.first < obj.first) {
          if (tmp4.isSpacer) {
            obj1 = { first: null, last: null, isSpacer: true };
            obj1.first = tmp4.first;
            num3 = 1;
            obj1.last = obj.first - 1;
            arr1 = items.push(obj1);
          } else {
            obj.first = tmp4.first;
          }
        }
        items1 = [];
        if (tmp8.last > obj.last) {
          if (tmp8.isSpacer) {
            obj4 = { first: null, last: null, isSpacer: true };
            num4 = 1;
            obj4.first = obj.last + 1;
            obj4.last = tmp8.last;
            arr6 = items1.push(obj4);
          } else {
            obj.last = tmp8.last;
          }
        }
        items2 = [];
        tmp15 = items2;
        tmp16 = items;
        num5 = 0;
        applyArgumentsResult = HermesBuiltin.applyArguments(items, 0);
        items2[applyArgumentsResult] = obj;
        num6 = 1;
        tmp18 = items2;
        tmp19 = items1;
        applyArgumentsResult1 = HermesBuiltin.applyArguments(items1, applyArgumentsResult + 1);
        _regions = self._regions;
        splice = _regions.splice;
        items3 = [, ];
        items3[0] = tmp5;
        items3[1] = tmp9 - tmp5 + 1;
        num7 = 2;
        tmp21 = items3;
        tmp22 = items2;
        applyArgumentsResult2 = HermesBuiltin.applyArguments(items2, 2);
        tmp24 = splice;
        tmp25 = items3;
        tmp26 = _regions;
        applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items3, _regions);
        return;
      }
    }
    numCells() {
      return this._numCells;
    }
    equals(global) {
      self = this;
      closure_0 = global;
      everyResult = this._numCells === global._numCells && self._regions.length === global._regions.length;
      if (everyResult) {
        _regions = self._regions;
        everyResult = _regions.every(() => {
  var arg0, arg1;

  const tmp = closure_0;
  return arg0.first === closure_0._regions[arg1].first && arg0.last === tmp._regions[arg1].last && arg0.isSpacer === tmp._regions[arg1].isSpacer;

});
      }
      return everyResult;
    }
    _findRegion(global) {
      diff = this._regions.length - 1;
      num = 0;
      if (0 <= diff) {
        while (true) {
          _Math = Math;
          rounded = Math.floor((num + diff) / 2);
          tmp4 = tmp._regions[rounded];
          tmp5 = diff;
          tmp6 = num;
          if (global >= tmp4.first) {
            if (global <= tmp4.last) {
              break;
            }
          }
          if (global < tmp4.first) {
            diff1 = rounded - 1;
            sum = num;
          } else {
            diff1 = diff;
            sum = num;
            if (global > tmp4.last) {
              sum = rounded + 1;
              diff1 = diff;
            }
          }
          diff = diff1;
          num = sum;
        }
        items = [, ];
        items[0] = tmp4;
        items[1] = rounded;
        return items;
      }
      defaultResult = closure_1_0.default(false, "A region was not found containing cellIdx " + global);
      return;
    }
  }
  const prototype = CellRenderMask.prototype;
  closure_1 = CellRenderMask;
}
