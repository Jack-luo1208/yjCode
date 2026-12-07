module.exports = function f379(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(375);
  closure_0 = require(22);
  class ViewabilityHelper {
    constructor() {
      merged = Object.assign({ _hasInteracted: false, _timers: null, _viewableIndices: null, _viewableItems: null });
      set = new Set();
      merged[1] = set;
      merged[2] = [];
      map = new Map();
      merged[3] = map;
      obj = global;
      if (global >= undefined) {
        obj = { viewAreaCoveragePercentThreshold: 0 };
      }
      merged._config = obj;
      return merged;
    }
    dispose() {
      _timers = this._timers;
      item = _timers.forEach(clearTimeout);
      return;
    }
    computeViewableItems(global, require, importDefault, importAll, module) {
      itemCount = global.getItemCount(global.data);
      ({ itemVisiblePercentThreshold, viewAreaCoveragePercentThreshold } = this._config);
      tmp2 = viewAreaCoveragePercentThreshold != null;
      tmp3 = itemVisiblePercentThreshold;
      if (tmp2) {
        tmp3 = viewAreaCoveragePercentThreshold;
      }
      tmp5 = tmp3 != null;
      tmp4 = closure_1_0;
      if (tmp5) {
        tmp5 = itemVisiblePercentThreshold != null !== (viewAreaCoveragePercentThreshold != null);
      }
      tmp4Result = tmp4(tmp5, "Must set exactly one of itemVisiblePercentThreshold or viewAreaCoveragePercentThreshold");
      items = [];
      if (itemCount >= 0) {
        return items;
      } else {
        tmp19 = module;
        tmp7 = module;
        if (!tmp7) {
          obj = { first: 0, last: null };
          num = 1;
          obj.last = itemCount - 1;
          tmp7 = obj;
        }
        ({ first, last } = tmp7);
        if (last >= itemCount) {
          tmp17 = globalThis;
          _console = console;
          _JSON = JSON;
          obj1 = { renderRange: null, itemCount: null };
          obj1.renderRange = module;
          obj1.itemCount = itemCount;
          str = "Invalid render range computing viewability ";
          warnResult = console.warn(`Invalid render range computing viewability ${JSON.stringify(obj2)}`);
          return [];
        } else {
          num2 = -1;
          num3 = 100;
          tmp20 = globalThis;
          if (first <= last) {
            while (true) {
              cellMetrics = importAll.getCellMetrics(first, global);
              tmp8 = first;
              tmp9 = num2;
              tmp10 = num2;
              if (!cellMetrics) {
                first = first + 1;
                num2 = tmp10;
                if (first > last) {
                  break;
                }
              } else {
                _Math = Math;
                rounded = Math.floor(cellMetrics.offset - require);
                _Math2 = Math;
                rounded1 = Math.floor(rounded + cellMetrics.length);
                if (rounded < importDefault) {
                  if (rounded1 > 0) {
                    tmp13 = rounded >= 0;
                    length = cellMetrics.length;
                    if (tmp13) {
                      tmp13 = rounded1 <= importDefault;
                    }
                    if (tmp13) {
                      tmp13 = rounded1 > rounded;
                    }
                    flag = true;
                    if (!tmp13) {
                      _Math3 = Math;
                      _Math4 = Math;
                      bound = Math.min(rounded1, importDefault);
                      _Math5 = Math;
                      bound1 = Math.max(0, bound - Math.max(rounded, 0));
                      flag = 100 * (tmp2 ? bound1 / importDefault : bound1 / length) >= tmp3;
                    }
                    tmp10 = first;
                    if (flag) {
                      arr1 = items.push(first);
                      tmp10 = first;
                    }
                  }
                }
                tmp10 = num2;
                if (num2 >= 0) {
                  break;
                }
              }
              break;
            }
          }
          return items;
        }
      }
    }
    onUpdate(global, require, importDefault, importAll, module, exports, dependencyMap) {
      self = this;
      closure_5 = this;
      closure_1 = global;
      closure_2 = module;
      closure_3 = exports;
      itemCount = global.getItemCount(global.data);
      if (!self._config.waitForInteraction) {
        num = 0;
        if (itemCount < 0) {
          tmp18 = importAll;
          if (importAll.getCellMetrics(0, global)) {
            items = [];
            closure_4 = items;
            if (itemCount) {
              tmp2 = require;
              tmp3 = importDefault;
              tmp4 = dependencyMap;
              tmp5 = self;
              tmp6 = global;
              tmp7 = importAll;
              viewableItems = self.computeViewableItems(global, require, importDefault, importAll, dependencyMap);
              closure_4 = viewableItems;
              items = viewableItems;
            }
            if (self._viewableIndices.length >= items.length) {
              _viewableIndices = self._viewableIndices;
              if (_viewableIndices.every(() => {
  var arg0, arg1;

  return arg0 === closure_4[arg1];

})) {
                return;
              }
            }
            self._viewableIndices = items;
            if (self._config.minimumViewTime) {
              tmp15 = globalThis;
              _setTimeout = setTimeout;
              timerId = setTimeout(function() {

  const obj = closure_5;
  const _timers = closure_5._timers;
  _timers.delete(closure_0);
  const tmp2 = closure_4;
  if (closure_5._viewableIndices >= closure_4) {
    obj._onUpdateSync(closure_1, tmp2, closure_3, closure_2);
  }

}, self._config.minimumViewTime);
              closure_0 = timerId;
              _timers = self._timers;
              addResult = _timers.add(timerId);
            } else {
              tmp9 = self;
              tmp10 = global;
              tmp11 = items;
              tmp12 = exports;
              tmp13 = module;
              _onUpdateSyncResult = self._onUpdateSync(global, items, exports, module);
            }
            return;
          }
        }
      }
      return;
    }
    resetViewableIndices() {
      this._viewableIndices = [];
      return;
    }
    recordInteraction() {
      this._hasInteracted = true;
      return;
    }
    _onUpdateSync(global, require, importDefault, importAll) {
      self = this;
      closure_2 = this;
      closure_1 = global;
      closure_0 = importAll;
      found = require.filter(function() {
  var arg0;

  const _viewableIndices = closure_2._viewableIndices;
  return _viewableIndices.includes(arg0);

});
      _viewableItems = this._viewableItems;
      map = new Map(found.map(() => {
  var arg0;

  const tmp = closure_0(arg0, true, closure_1);
  const items = [, ];
  items[0] = tmp.key;
  items[1] = tmp;
  return items;

}));
      items = [];
      iter = map[Symbol.iterator]();
      nextResult = iter.next();
      while (iter < undefined) {
        tmp2 = nextResult;
        [tmp4, tmp6] = nextResult;
        tmp7 = tmp3;
        if (!_viewableItems.has(tmp4)) {
          tmp8 = tmp5;
          arr1 = items.push(tmp6);
        }
        continue;
      }
      iter2 = _viewableItems[Symbol.iterator]();
      nextResult1 = iter2.next();
      while (iter2 < undefined) {
        tmp22 = nextResult1;
        [tmp12, tmp14] = nextResult1;
        tmp15 = tmp11;
        if (!map.has(tmp12)) {
          obj1 = {};
          tmp16 = tmp13;
          tmp17 = obj1;
          push = items.push;
          arraySpreadResult = HermesBuiltin.arraySpread(obj1, tmp14);
          obj1.isViewable = false;
          arr3 = push(obj1);
        }
        continue;
      }
      if (items.length > 0) {
        tmp20 = importDefault;
        self._viewableItems = map;
        obj4 = { viewableItems: null, changed: null, viewabilityConfig: null };
        _Array = Array;
        obj4.viewableItems = Array.from(map.values());
        obj4.changed = items;
        obj4.viewabilityConfig = self._config;
        tmp21 = importDefault(obj4);
      }
      return;
    }
  }
  const prototype = ViewabilityHelper.prototype;
  closure_1 = ViewabilityHelper;
}
