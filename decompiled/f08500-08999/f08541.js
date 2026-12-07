function finalize() {
  closure_1_0.removeListener("readyForJSFinalization", closure_1_0.finalize);
  closure_1_0.abortCleanupFunction();
  closure_1_0.removeAllListeners("didReceiveResponseData");
  closure_1_0.removeAllListeners("didComplete");
  closure_1_0.removeAllListeners("didFailWithError");
}
