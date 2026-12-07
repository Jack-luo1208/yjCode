module.exports = function f142(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  closure_1 = require;
  closure_2 = dependencyMap;
  closure_5 = function setUpPerformance() {

  try {
  } catch (e) {
    const tmp = closure_4;
    if (!tmp) {
      closure_4 = true;
      const self = this;
      const self2 = this;
      const _default = new closure_1(closure_2[1]).default();
      closure_0.performance = _default;
      closure_3.polyfillGlobal("EventCounts", () => {

  return closure_1(closure_2[2]).EventCounts_public;

});
      closure_3.polyfillGlobal("Performance", () => {

  return closure_1(closure_2[1]).Performance_public;

});
      closure_3.polyfillGlobal("PerformanceEntry", () => {

  return closure_1(closure_2[3]).PerformanceEntry_public;

});
      closure_3.polyfillGlobal("PerformanceEventTiming", () => {

  return closure_1(closure_2[2]).PerformanceEventTiming_public;

});
      closure_3.polyfillGlobal("PerformanceLongTaskTiming", function() {

  return closure_1(closure_2[4]).PerformanceLongTaskTiming_public;

});
      closure_3.polyfillGlobal("PerformanceMark", function() {

  return closure_1(closure_2[5]).PerformanceMark;

});
      closure_3.polyfillGlobal("PerformanceMeasure", function() {

  return closure_1(closure_2[5]).PerformanceMeasure_public;

});
      closure_3.polyfillGlobal("PerformanceObserver", function() {

  return closure_1(closure_2[6]).PerformanceObserver;

});
      closure_3.polyfillGlobal("PerformanceObserverEntryList", function() {

  return closure_1(closure_2[6]).PerformanceObserverEntryList_public;

});
      closure_3.polyfillGlobal("PerformanceResourceTiming", function() {

  return closure_1(closure_2[7]).PerformanceResourceTiming_public;

});
      closure_3.polyfillGlobal("TaskAttributionTiming", function() {

  return closure_1(closure_2[4]).TaskAttributionTiming_public;

});
    }
  }

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  closure_3 = require(8);
  closure_4 = false;
}
