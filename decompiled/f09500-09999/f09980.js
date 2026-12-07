function saveVersion() {
  if (closure_23) {
    const trimmed = closure_7.trim();
    closure_0 = trimmed;
    if (trimmed) {
      const versions = tmp.versions;
      const sum = versions.reduce(() => { /* body not rendered: F10992 */ }, 0) + 1;
      closure_1 = sum;
      closure_4(() => { /* body not rendered: F10993 */ });
      const obj = { version: null };
      obj.version = sum;
      closure_21(closure_1("modes.saved", obj));
      closure_22(null);
      closure_10(null);
    } else {
      closure_22(closure_1("modes.promptEmpty"));
    }
  }
}
