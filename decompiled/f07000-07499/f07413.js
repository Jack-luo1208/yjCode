function asUrl(arg0) {
  const uRL = new URL(arg0);
  uRL.hash = "";
  return uRL;
}
