function readBlobAsArrayBuffer(arg0) {
  const fileReader = new FileReader();
  closure_0 = fileReader;
  const promise = new Promise(function() { /* body not rendered: F10247 */ });
  const asArrayBuffer = fileReader.readAsArrayBuffer(arg0);
  return promise;
}
