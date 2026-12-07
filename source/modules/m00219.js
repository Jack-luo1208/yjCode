module.exports = function f221(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  let tmp5;
  let tmp7;
  closure_0 = require;
  closure_1 = dependencyMap;
  exports.setWrapperComponentProvider = function setWrapperComponentProvider() {
  var arg0;

  closure_11 = arg0;

};
  exports.setRootViewStyleProvider = function setRootViewStyleProvider() {
  var arg0;

  closure_12 = arg0;

};
  exports.registerConfig = function registerConfig() {
  var arg0;

  const item = arg0.forEach(() => {
  var arg0;

  if (arg0.run) {
    closure_6[arg0.appKey] = arg0.run;
  } else {
    closure_5.default(arg0.component != null, "AppRegistry.registerConfig(...): Every config is expected to set either `run` or `component`, but `%s` has neither.", arg0.appKey);
    const appKey = arg0.appKey;
    closure_0 = appKey;
    closure_1 = arg0.component;
    closure_6[appKey] = function() { /* body not rendered: F7987 */ };
    if (arg0.section >= true) {
      closure_7[appKey] = tmp4[appKey];
    }
  }

});

};
  exports.registerComponent = function registerComponent() {
  var arg0, arg1, arg2;

  try {
  } catch (e) {
    closure_0 = arg0;
    closure_1 = arg1;
    closure_6[arg0] = function() { /* body not rendered: F7987 */ };
    if (arg2 >= true) {
      closure_7[arg0] = tmp3[arg0];
    }
    return arg0;
  }

};
  exports.registerRunnable = function registerRunnable() {
  var arg0, arg1;

  closure_6[arg0] = arg1;
  return arg0;

};
  exports.registerSection = function registerSection() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_1 = arg1;
  closure_6[arg0] = function() { /* body not rendered: F7987 */ };
  closure_7[arg0] = closure_6[arg0];

};
  exports.getAppKeys = function getAppKeys() {

  return Object.keys(closure_6);

};
  exports.getSectionKeys = function getSectionKeys() {

  return Object.keys(closure_7);

};
  exports.getSections = function getSections() {

  let obj;
  try {
    obj = {};
  } catch (e) {
    HermesBuiltin.arraySpread(obj, closure_7);
    return obj;
  }

};
  exports.getRunnable = function getRunnable() {
  var arg0;

  return closure_6[arg0];

};
  exports.getRegistry = function getRegistry() {

  const obj = { sections: Object.keys(closure_7), runnables: null };
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, closure_6);
  obj.runnables = obj1;
  return obj;

};
  exports.setComponentProviderInstrumentationHook = function setComponentProviderInstrumentationHook() {
  var arg0;

  closure_10 = arg0;

};
  exports.runApplication = function runApplication() {
  var arg0, arg1, arg2;

  if (arg0 < "LogBox") {
    const _HermesInternal = HermesInternal;
    const _console = console;
    console.log("Running \"" + arg0 + "\"" + "");
  }
  closure_5.default(closure_6[arg0], `${"\"" + arg0 + "\" has not been registered. This can happen if:\n"}* Metro (the local dev server) is run from the wrong folder. Check if Metro is running, stop it and restart it in the current project.
  * A module failed to load due to an error and \`AppRegistry.registerComponent\` wasn't called.`);
  closure_6[arg0](arg1, closure_3.coerceDisplayMode(arg2));

};
  exports.setSurfaceProps = function setSurfaceProps() { /* body not rendered: F2923 */ };
  exports.unmountApplicationComponentAtRootTag = function unmountApplicationComponentAtRootTag() { /* body not rendered: F2924 */ };
  exports.registerHeadlessTask = function registerHeadlessTask() {
  var arg0, arg1;

  const obj = closure_8;
  if (closure_8.has(arg0)) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("registerHeadlessTask or registerCancellableHeadlessTask called multiple times for same key '" + arg0 + "'");
  }
  const fn = function() { /* body not rendered: F7988 */ };
  const result = obj.set(arg0, arg1);
  const result1 = closure_9.set(arg0, fn);

};
  exports.registerCancellableHeadlessTask = function registerCancellableHeadlessTask() {
  var arg0, arg1, arg2;

  const obj = closure_8;
  if (closure_8.has(arg0)) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("registerHeadlessTask or registerCancellableHeadlessTask called multiple times for same key '" + arg0 + "'");
  }
  const result = obj.set(arg0, arg1);
  const result1 = closure_9.set(arg0, arg2);

};
  exports.startHeadlessTask = function startHeadlessTask() {
  var arg0, arg1, arg2;

  closure_0 = arg0;
  const _default = closure_0(closure_1[5]).default;
  closure_1 = _default;
  const value = closure_8.get(arg1);
  if (value) {
    const promise = value()(arg2);
    const nextPromise = promise.then(function() {

  const obj = closure_1;
  if (obj) {
    obj.notifyTaskFinished(closure_0);
  }

});
    nextPromise.catch(() => { /* body not rendered: F7990 */ });
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("No task registered for key " + arg1);
    if (_default) {
      _default.notifyTaskFinished(arg0);
    }
  }

};
  exports.cancelHeadlessTask = function cancelHeadlessTask() {
  var arg0, arg1;

  let obj;
  try {
    obj = closure_9;
  } catch (e) {
    const value = obj.get(arg1);
    if (value) {
      value()();
    } else {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("No task canceller registered for key '" + arg1 + "'");
      throw error;
    }
  }

};
  const _module = require(213);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_2 = tmp3;
  closure_3 = require(220);
  const _module1 = require(221);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_4 = tmp5;
  const _module2 = require(22);
  if (!_module2) {
    const obj4 = { default: null };
    obj4.default = _module2;
    tmp7 = obj4;
  } else {
    tmp7 = _module2;
  }
  closure_5 = tmp7;
  closure_6 = {};
  closure_7 = {};
  closure_8 = new Map();
  const map = new Map();
  closure_9 = new Map();
  closure_10 = function componentProviderInstrumentationHook() { /* body not rendered: F2929 */ };
  const map1 = new Map();
}
