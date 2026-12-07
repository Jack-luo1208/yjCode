function f11116(arg0, arg1) {
  closure_129_0 = arg0;
  const fileReader = new FileReader();
  closure_129_1 = fileReader;
  fileReader.onload = function onload() { /* body not rendered: F11267 */ };
  fileReader.onerror = arg1;
  const asArrayBuffer = fileReader.readAsArrayBuffer(closure_1_0);
}
