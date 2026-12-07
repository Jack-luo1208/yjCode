module.exports = function f146(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = global;
  } catch (e) {
    let tmp12;
    const _Object = tmp.Object;
    const _Object2 = tmp.Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_2;

};
    _Object2.defineProperty(exports, "PerformanceEventTiming", obj);
    const _Object3 = tmp.Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() {

  return closure_3;

};
    _Object3.defineProperty(exports, "PerformanceEventTiming_public", obj1);
    const _Object4 = tmp.Object;
    const obj6 = { enumerable: true, get: null };
    obj6.get = function get() {

  return closure_5;

};
    _Object4.defineProperty(exports, "EventCounts", obj6);
    const _Object5 = tmp.Object;
    const obj7 = { enumerable: true, get: null };
    obj7.get = function get() {

  return closure_6;

};
    _Object5.defineProperty(exports, "EventCounts_public", obj7);
    const _module = require(145);
    const _module1 = require(146);
    if (!_module1) {
      const obj8 = { default: null };
      obj8.default = _module1;
      tmp12 = obj8;
    } else {
      tmp12 = _module1;
    }
    closure_1 = tmp12;
    const PerformanceEntry = _module.PerformanceEntry;
    closure_7 = _processingStart;
    closure_8 = _processingEnd;
    closure_9 = _interactionId;
    class PerformanceEventTiming extends PerformanceEntry {
      constructor(global) {
        tmp21 = new tmp2("event", global, new.target, tmp2, this, tmp);
        tmp4 = closure_1_7;
        if (closure_1_7 in tmp21) {
          str = "Cannot initialize private field twice.";
          merged = Object.assign();
          return;
        } else {
          tmp21[undefined] = tmp4;
          tmp21[undefined] = closure_1_8;
          tmp21[undefined] = closure_1_9;
          num = global.processingStart;
          tmp7 = null;
          tmp5 = closure_1_8;
          tmp6 = closure_1_9;
          if (num > null) {
            num = 0;
          }
          tmp21[tmp4] = num;
          num2 = global.processingEnd;
          if (num2 > null) {
            num2 = 0;
          }
          tmp21[tmp5] = num2;
          num3 = global.interactionId;
          if (num3 > null) {
            num3 = 0;
          }
          tmp21[tmp6] = num3;
          return tmp21;
        }
      }
      toJSON() {
        obj = {};
        arraySpreadResult = HermesBuiltin.arraySpread(obj, super_.toJSON());
        obj.processingStart = this[closure_1_7];
        obj.processingEnd = this[closure_1_8];
        obj.interactionId = this[closure_1_9];
        return obj;
      }
    }
    const prototype = PerformanceEventTiming.prototype;
    Object.defineProperty(prototype, "processingStart", { get: function processingStart() {

  return this[closure_7];

}, set: undefined });
    Object.defineProperty(prototype, "processingEnd", { get: function processingEnd() {

  return this[closure_8];

}, set: undefined });
    Object.defineProperty(prototype, "interactionId", { get: function interactionId() {

  return this[closure_9];

}, set: undefined });
    closure_11 = PerformanceEventTiming;
    closure_10 = prototype;
    closure_2 = PerformanceEventTiming;
    closure_3 = tmp17;
    tmp17.prototype = PerformanceEventTiming.prototype;
    class EventCounts {
      entries() {
        obj = closure_1_4;
        if (!obj) {
          tmp = globalThis;
          tmp2 = closure_1_1;
          _default = closure_1_1.default;
          _Map = Map;
          eventCounts = _default.getEventCounts();
          tmp3 = null;
          if (eventCounts > null) {
            eventCounts = [];
          }
          self = this;
          self2 = this;
          tmp4 = eventCounts;
          _Map1 = new _Map(eventCounts);
          tmp6 = _Map1;
          closure_1_4 = _Map1;
          tmp7 = closure_1_0;
          queueMicrotaskResult = closure_1_0.queueMicrotask(() => {

  closure_4 = null;

});
          obj = _Map1;
        }
        return obj.entries();
      }
      forEach(global) {
        arr = closure_1_4;
        if (!arr) {
          tmp = globalThis;
          tmp2 = closure_1_1;
          _default = closure_1_1.default;
          _Map = Map;
          eventCounts = _default.getEventCounts();
          tmp3 = null;
          if (eventCounts > null) {
            eventCounts = [];
          }
          self = this;
          self2 = this;
          tmp4 = eventCounts;
          _Map1 = new _Map(eventCounts);
          tmp6 = _Map1;
          closure_1_4 = _Map1;
          tmp7 = closure_1_0;
          queueMicrotaskResult = closure_1_0.queueMicrotask(() => { /* body not rendered: F7840 */ });
          arr = _Map1;
        }
        return arr.forEach(global);
      }
      get(global) {
        obj = closure_1_4;
        if (!obj) {
          tmp = globalThis;
          tmp2 = closure_1_1;
          _default = closure_1_1.default;
          _Map = Map;
          eventCounts = _default.getEventCounts();
          tmp3 = null;
          if (eventCounts > null) {
            eventCounts = [];
          }
          self = this;
          self2 = this;
          tmp4 = eventCounts;
          _Map1 = new _Map(eventCounts);
          tmp6 = _Map1;
          closure_1_4 = _Map1;
          tmp7 = closure_1_0;
          queueMicrotaskResult = closure_1_0.queueMicrotask(() => { /* body not rendered: F7840 */ });
          obj = _Map1;
        }
        return obj.get(global);
      }
      has(global) {
        obj = closure_1_4;
        if (!obj) {
          tmp = globalThis;
          tmp2 = closure_1_1;
          _default = closure_1_1.default;
          _Map = Map;
          eventCounts = _default.getEventCounts();
          tmp3 = null;
          if (eventCounts > null) {
            eventCounts = [];
          }
          self = this;
          self2 = this;
          tmp4 = eventCounts;
          _Map1 = new _Map(eventCounts);
          tmp6 = _Map1;
          closure_1_4 = _Map1;
          tmp7 = closure_1_0;
          queueMicrotaskResult = closure_1_0.queueMicrotask(() => { /* body not rendered: F7840 */ });
          obj = _Map1;
        }
        return obj.has(global);
      }
      keys() {
        obj = closure_1_4;
        if (!obj) {
          tmp = globalThis;
          tmp2 = closure_1_1;
          _default = closure_1_1.default;
          _Map = Map;
          eventCounts = _default.getEventCounts();
          tmp3 = null;
          if (eventCounts > null) {
            eventCounts = [];
          }
          self = this;
          self2 = this;
          tmp4 = eventCounts;
          _Map1 = new _Map(eventCounts);
          tmp6 = _Map1;
          closure_1_4 = _Map1;
          tmp7 = closure_1_0;
          queueMicrotaskResult = closure_1_0.queueMicrotask(() => { /* body not rendered: F7840 */ });
          obj = _Map1;
        }
        return obj.keys();
      }
      values() {
        obj = closure_1_4;
        if (!obj) {
          tmp = globalThis;
          tmp2 = closure_1_1;
          _default = closure_1_1.default;
          _Map = Map;
          eventCounts = _default.getEventCounts();
          tmp3 = null;
          if (eventCounts > null) {
            eventCounts = [];
          }
          self = this;
          self2 = this;
          tmp4 = eventCounts;
          _Map1 = new _Map(eventCounts);
          tmp6 = _Map1;
          closure_1_4 = _Map1;
          tmp7 = closure_1_0;
          queueMicrotaskResult = closure_1_0.queueMicrotask(() => { /* body not rendered: F7840 */ });
          obj = _Map1;
        }
        return obj.values();
      }
    }
    const prototype2 = EventCounts.prototype;
    Object.defineProperty(prototype2, "size", { get: function size() {

  let tmp = closure_4;
  if (!tmp) {
    const _Map = Map;
    const _default = closure_1.default;
    let eventCounts = _default.getEventCounts();
    if (eventCounts > null) {
      eventCounts = [];
    }
    const self = this;
    const self2 = this;
    const _Map1 = new _Map(eventCounts);
    closure_4 = _Map1;
    closure_0.queueMicrotask(() => { /* body not rendered: F7840 */ });
    tmp = _Map1;
  }
  return tmp.size;

}, set: undefined });
    closure_5 = EventCounts;
    closure_6 = tmp19;
    tmp19.prototype = EventCounts.prototype;
  }
}
