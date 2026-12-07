module.exports = function f1022(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function BrowserHistorySync() {
  var arg0;

  const adapter = arg0.adapter;
  closure_129_0 = adapter;
  closure_129_1 = undefined;
  const enqueueRoutingIntent = closure_3.useEnqueueRoutingIntent();
  closure_129_1 = enqueueRoutingIntent;
  const items = [, ];
  items[0] = adapter;
  items[1] = enqueueRoutingIntent;
  const effect = closure_2().useEffect(() => {

  return closure_0.listen(function() {
  var arg0;

  const action = { type: "BROWSER_HISTORY_CHANGED", payload: arg0 };
  closure_1(action);

});

}, items);
  return null;

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "BrowserHistorySync", obj);
  closure_3 = require(689);
}
