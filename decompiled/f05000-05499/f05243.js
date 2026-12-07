function parseUrlUsingCustomBase(arg0) {
  const uRL = new URL(arg0, "file:");
  return uRL;
}
