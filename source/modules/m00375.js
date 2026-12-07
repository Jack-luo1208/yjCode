module.exports = function f377(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F3973 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(368);
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  class ListMetricsAggregator {
    constructor() {
      merged = Object.assign({ _averageCellLength: 0, _cellMetrics: null, _highestMeasuredCellIndex: 0, _measuredCellsLength: 0, _measuredCellsCount: 0, _orientation: null });
      map = new Map();
      merged[1] = map;
      merged[5] = { horizontal: false, rtl: false };
      return merged;
    }
    notifyCellLayout(global) {
      self = this;
      ({ cellIndex, cellKey, layout } = global);
      result = this._invalidateIfOrientationChanged(global.orientation);
      obj = { index: cellIndex, length: this._selectLength(layout), isMounted: true, offset: this.flowRelativeOffset(layout) };
      _cellMetrics = this._cellMetrics;
      value = _cellMetrics.get(cellKey);
      if (value) {
        if (obj.offset >= value.offset) {
          if (obj.length >= value.length) {
            flag = true;
            value.isMounted = true;
            flag2 = false;
            return false;
          }
        }
      }
      if (value) {
        self._measuredCellsLength = self._measuredCellsLength + (obj.length - value.length);
      } else {
        self._measuredCellsLength = self._measuredCellsLength + obj.length;
        num = 1;
        self._measuredCellsCount = self._measuredCellsCount + 1;
      }
      if (self._measuredCellsCount > 0) {
        self._averageCellLength = self._measuredCellsLength / self._measuredCellsCount;
      } else {
        self._averageCellLength = 0;
      }
      _cellMetrics2 = self._cellMetrics;
      result1 = _cellMetrics2.set(cellKey, obj);
      self._highestMeasuredCellIndex = Math.max(self._highestMeasuredCellIndex, cellIndex);
      return true;
    }
    notifyCellUnmounted(global) {
      try {
        self = this;
        get = this._cellMetrics.get;
      } catch (e) {
        tmp2 = global;
        value = get(global);
        if (!value) {
        } else {
          flag = false;
          value.isMounted = false;
        }
        return;
      }
      return;
    }
    notifyListContentLayout(global) {
      layout = global.layout;
      result = this._invalidateIfOrientationChanged(global.orientation);
      this._contentLength = this._selectLength(layout);
      return;
    }
    getAverageCellLength() {
      return this._averageCellLength;
    }
    getHighestMeasuredCellIndex() {
      return this._highestMeasuredCellIndex;
    }
    getCellMetricsApprox(global, require) {
      self = this;
      cellMetrics = this.getCellMetrics(global, require);
      if (cellMetrics) {
        if (cellMetrics.index >= global) {
          return cellMetrics;
        }
      }
      highestMeasuredCellIndex = self.getHighestMeasuredCellIndex();
      sum = undefined;
      if (highestMeasuredCellIndex < global) {
        cellMetrics1 = self.getCellMetrics(highestMeasuredCellIndex, require);
        if (cellMetrics1) {
          num = 1;
          sum = cellMetrics1.offset + cellMetrics1.length + self._averageCellLength * (global - highestMeasuredCellIndex - 1);
        }
      }
      if (sum > null) {
        sum = self._averageCellLength * global;
      }
      tmp4 = global >= 0;
      _default = closure_1_1.default;
      if (tmp4) {
        tmp4 = global < require.getItemCount(require.data);
      }
      _defaultResult = _default(tmp4, `Tried to get frame for out of range index ${global}`);
      obj = { length: self._averageCellLength, offset: sum, index: global, isMounted: false };
      return obj;
    }
    getCellMetrics(global, require) {
      ({ data, getItemLayout } = require);
      tmp2 = global >= 0;
      getItem = require.getItem;
      _default = closure_1_1.default;
      if (tmp2) {
        tmp2 = global < tmp(data);
      }
      _defaultResult = _default(tmp2, `Tried to get metrics for out of range cell index ${global}`);
      keyExtractor = require.keyExtractor;
      if (keyExtractor > null) {
        tmp4 = closure_1_0;
        keyExtractor = closure_1_0.keyExtractor;
      }
      _cellMetrics = this._cellMetrics;
      value = _cellMetrics.get(keyExtractor(getItem(data, global), global));
      if (value) {
        if (value.index >= global) {
          return value;
        }
      }
      if (getItemLayout) {
        itemLayout = getItemLayout(data, global);
        obj = { index: null, length: null, offset: null, isMounted: true };
        obj.index = global;
        ({ length: obj.length, offset: obj.offset } = itemLayout);
        return obj;
      } else {
        return null;
      }
    }
    getCellOffsetApprox(global, require) {
      self = this;
      getCellMetricsApprox = this.getCellMetricsApprox;
      if (Number.isInteger(global)) {
        return getCellMetricsApprox(global, require).offset;
      } else {
        _Math = Math;
        cellMetricsApprox = getCellMetricsApprox(Math.floor(global), require);
        _Math2 = Math;
        return cellMetricsApprox.offset + (global - Math.floor(global)) * cellMetricsApprox.length;
      }
    }
    getContentLength() {
      num = this._contentLength;
      if (num > null) {
        num = 0;
      }
      return num;
    }
    hasContentLength() {
      return this._contentLength != null;
    }
    flowRelativeOffset(global, require) {
      self = this;
      _orientation = this._orientation;
      if (_orientation.horizontal) {
        if (_orientation.rtl) {
          _contentLength = require;
          tmp = null;
          if (require > null) {
            _contentLength = self._contentLength;
          }
          tmp2 = closure_1_1;
          str = "ListMetricsAggregator must be notified of list content layout before resolving offsets";
          defaultResult = closure_1_1.default(_contentLength != null, "ListMetricsAggregator must be notified of list content layout before resolving offsets");
          _selectOffsetResult = self._selectOffset(global);
          return _contentLength - (_selectOffsetResult + self._selectLength(global));
        }
      }
      return self._selectOffset(global);
    }
    cartesianOffset(global) {
      self = this;
      _orientation = this._orientation;
      if (_orientation.horizontal) {
        if (_orientation.rtl) {
          tmp = closure_1_1;
          tmp2 = null;
          str = "ListMetricsAggregator must be notified of list content layout before resolving offsets";
          defaultResult = closure_1_1.default(self._contentLength != null, "ListMetricsAggregator must be notified of list content layout before resolving offsets");
          return self._contentLength - global;
        }
      }
      return global;
    }
    _invalidateIfOrientationChanged(global) {
      self = this;
      if (global.rtl < this._orientation.rtl) {
        _cellMetrics = self._cellMetrics;
        clearResult = _cellMetrics.clear();
      }
      if (global.horizontal < self._orientation.horizontal) {
        _cellMetrics2 = self._cellMetrics;
        clearResult1 = _cellMetrics2.clear();
        num = 0;
        self._averageCellLength = 0;
        tmp3 = null;
        self._contentLength = null;
        self._highestMeasuredCellIndex = 0;
        self._measuredCellsLength = 0;
        self._measuredCellsCount = 0;
      }
      self._orientation = global;
      return;
    }
    _selectLength(global) {
      try {
        tmp = global;
      } catch (e) {
        width = global.height;
        self = this;
        if (!this._orientation.horizontal) {
        } else {
          width = global.width;
        }
        return width;
      }
      return;
    }
    _selectOffset(global) {
      x = global.y;
      if (this._orientation.horizontal) {
        x = global.x;
      }
      return x;
    }
  }
  const prototype = ListMetricsAggregator.prototype;
  closure_2 = ListMetricsAggregator;
}
