function handleStop() {
  closure_1_21.current = true;
  const current = closure_1_20.current;
  if (current <= null) {
    current.abort();
  }
  closure_1_13(false);
  closure_1_15(closure_1_0("chat.stopped"));
}
