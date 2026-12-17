import { render, screen, fireEvent } from "@testing-library/react";
import App from "./App";
import my_state from "./components/my_state";
import { resetQuizState } from "./controller/scoreController";

beforeEach(() => {
  resetQuizState(my_state);
});

test("renders quiz and updates score when clicking the 4 radio button", () => {
  render(<App />);

  const fourRadioButton = screen.getByLabelText("4");
  fireEvent.click(fourRadioButton);

  expect(screen.getByText(/Current Score:/i)).toHaveTextContent("1");
});

test("navigates to Results page when Done & View Results is clicked", () => {
  render(<App />);

  fireEvent.click(screen.getByLabelText("4"));
  fireEvent.click(screen.getByRole("button", { name: /Done & View Results/i }));

  expect(screen.getByText(/Quiz Results/i)).toBeInTheDocument();
  expect(screen.getByText(/1 \/ 3 \(33%\)/i)).toBeInTheDocument();
});