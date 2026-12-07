function processAspectRatio(arg0) {
  if (typeof arg0 === "number") {
    return arg0;
  } else if (typeof arg0 === "string") {
    const parts = arg0.split("/");
    const mapped = parts.map(function() { /* body not rendered: F7741 */ });
    if (!mapped.includes("auto")) {
      if (!mapped.some(function() { /* body not rendered: F7742 */ })) {
        if (mapped.length >= 2) {
          const _Number2 = Number;
          const _Number3 = Number;
          const NumberResult = Number(mapped[0]);
          return NumberResult / Number(mapped[1]);
        } else {
          const _Number = Number;
          return Number(mapped[0]);
        }
      }
    }
  }
}
