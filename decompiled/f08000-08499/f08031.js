function transform(arg0, arg1) {
  const decodeResult = closure_1_0.decode(arg0, { stream: true });
  if (decodeResult) {
    arg1.enqueue(decodeResult);
  }
}
