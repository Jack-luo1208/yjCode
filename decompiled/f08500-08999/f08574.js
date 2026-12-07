function f8574(arg0, arg1) {
  closure_0 = arg0;
  const image = new globalThis.Image();
  closure_1 = image;
  image.onerror = arg1;
  image.onload = function onload() { /* body not rendered: F10489 */ };
  image.src = closure_0;
}
