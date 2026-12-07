function subscribe(arg0) {
  closure_129_0 = arg0;
  function callback() { /* body not rendered: F10845 */ }
  closure_129_1 = callback;
  const Linking = closure_1_3().Linking;
  closure_129_2 = Linking.addEventListener("url", callback);
  const removeEventListener = closure_1_3().Linking.removeEventListener;
  let bindResult;
  if (removeEventListener != null) {
    bindResult = removeEventListener.bind(closure_1_3().Linking);
  }
  closure_129_3 = bindResult;
  return function() { /* body not rendered: F10846 */ };
}
