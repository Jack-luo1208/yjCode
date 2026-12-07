function f9024(arg0) {
  const current = closure_1_0.current;
  if (current) {
    arg0(current);
  } else {
    const _console = console;
    console.warn("Reference to native search bar component has not been updated yet");
  }
}
