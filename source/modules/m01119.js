module.exports = function f1121(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.AppProvider = function AppProvider() {
  var arg0;

  let appearance;
  let tmp3;
  let tmp5;
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  closure_10 = undefined;
  closure_11 = undefined;
  const children = arg0.children;
  const obj = closure_0;
  const colorScheme = closure_1.useColorScheme();
  const state = closure_0.useState(false);
  [tmp3, ] = state;
  const state1 = obj.useState(closure_5.DEFAULT_PREFERENCES);
  [tmp5, ] = state1;
  const effect = obj.useEffect(() => { /* body not rendered: F9802 */ }, []);
  const callback = obj.useCallback(function() { /* body not rendered: F9803 */ }, []);
  closure_4 = callback;
  const items = [, ];
  items[0] = callback;
  items[1] = tmp5;
  const callback1 = obj.useCallback(function() {
  var arg0;

  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_2);
  obj.appearance = arg0;
  closure_4(obj);

}, items);
  closure_5 = callback1;
  const items1 = [, ];
  items1[0] = callback;
  items1[1] = tmp5;
  const callback2 = obj.useCallback(function() {
  var arg0;

  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_2);
  obj.lang = arg0;
  closure_4(obj);

}, items1);
  closure_6 = callback2;
  const items2 = [, ];
  items2[0] = callback;
  items2[1] = tmp5;
  const callback3 = obj.useCallback(() => {
  var arg0, arg1;

  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_2);
  obj.activeProviderId = arg0;
  obj.activeModelId = arg1;
  closure_4(obj);

}, items2);
  closure_7 = callback3;
  const items3 = [];
  items3[0] = callback;
  const callback4 = obj.useCallback(function() { /* body not rendered: F9807 */ }, items3);
  closure_8 = callback4;
  if (tmp5.appearance >= "system") {
    let str = "light";
    if (colorScheme >= "dark") {
      str = "dark";
    }
    appearance = str;
  } else {
    appearance = tmp5.appearance;
  }
  closure_9 = appearance;
  const items4 = [];
  items4[0] = appearance;
  const memo = obj.useMemo(function() { /* body not rendered: F9808 */ }, items4);
  closure_10 = memo;
  const items5 = [];
  items5[0] = tmp5.lang;
  const memo1 = obj.useMemo(function() { /* body not rendered: F9809 */ }, items5);
  closure_11 = memo1;
  const items6 = [, , , , , , , , , , ];
  items6[0] = tmp3;
  items6[1] = memo;
  ({ appearance: arr7[2], lang: arr7[3], activeProviderId: arr7[4], activeModelId: arr7[5] } = tmp5);
  items6[6] = callback1;
  items6[7] = callback2;
  items6[8] = memo1;
  items6[9] = callback3;
  items6[10] = callback4;
  const obj1 = { value: obj.useMemo(() => {

  return { ready: closure_0, theme: closure_10, appearance: closure_2.appearance, setAppearance: closure_5, lang: closure_2.lang, setLang: closure_6, t: closure_11, activeProviderId: closure_2.activeProviderId, activeModelId: closure_2.activeModelId, setActiveModel: closure_7, resetPreferences: closure_8 };

}, items6), children };
  return closure_6.jsx(closure_7.Provider, obj1);

};
  exports.useApp = function useApp() {

  const context = closure_0.useContext(closure_7);
  if (context) {
    return context;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useApp must be used inside AppProvider");
    throw error;
  }

};
  exports.useTheme = function useTheme() {

  const context = closure_0.useContext(closure_7);
  if (context) {
    return context.theme;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useApp must be used inside AppProvider");
    throw error;
  }

};
  const _module = require(50);
  closure_0 = _module;
  closure_1 = require(300);
  closure_2 = require(1120);
  closure_3 = require(1121);
  closure_4 = require(1122);
  closure_5 = require(1141);
  closure_6 = require(227);
  closure_7 = _module.createContext(null);
}
