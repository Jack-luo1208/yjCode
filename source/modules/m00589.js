module.exports = function f591(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.AppEntryNotFound = function AppEntryNotFound() {

  const obj = { style: closure_2.container, children: null };
  const jsxs = closure_0.jsxs;
  const View = closure_1.View;
  const items = [, ];
  const obj1 = { style: closure_2.errorTitle, children: "App entry not found" };
  items[0] = closure_0.jsx(closure_1.Text, obj1);
  const obj4 = { style: closure_2.errorDescription, children: "The app entry point named \"main\" was not registered. This may be due to an uncaught error thrown from a module's top-level code. Refer to the CLI logs and the native device logs for more detail." };
  items[1] = closure_0.jsx(closure_1.Text, obj4);
  obj.children = items;
  return jsxs(View, obj);

};
  closure_0 = require(227);
  const _module = require(300);
  closure_1 = _module;
  const StyleSheet = _module.StyleSheet;
  closure_2 = StyleSheet.create({ container: { flex: 1, justifyContent: "center", padding: 20, backgroundColor: "#f2f2f2" }, errorTitle: { fontSize: 24, fontWeight: "bold", color: "#d32f2f", textAlign: "center", marginBottom: 24 }, errorDescription: { fontSize: 16, color: "#333", textAlign: "center" } });
}
