function f8565(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  const addListener = closure_1_0.Networking.addListener;
  const bindResult = addListener.bind();
  closure_5 = bindResult("didReceiveNetworkData", () => { /* body not rendered: F10481 */ });
  closure_8 = bindResult("didReceiveNetworkIncrementalData", function() { /* body not rendered: F10482 */ });
  closure_7 = bindResult("didReceiveNetworkResponse", () => { /* body not rendered: F10483 */ });
  closure_6 = bindResult("didCompleteNetworkResponse", function() { /* body not rendered: F10484 */ });
  const Networking = closure_1_0.Networking;
  Networking.sendRequest("GET", "asyncRequest", closure_0, { "expo-platform": "android" }, "", "text", true, 0, () => { /* body not rendered: F10485 */ }, true);
}
