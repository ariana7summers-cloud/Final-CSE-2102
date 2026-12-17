import Quiz from "../components/Quiz";
import React from "react";
import {render, screen, fireEvent } from "@testing-library/react";
import MyState from "./MyState";
import my_state from "../components/my_state";
import { recordAnswer, resetQuizState } from "../controller/scoreController";

describe("MyState model - unit tests", () => {
    test("initialize score and count to 0", () => {
        const state = new MyState();
        expect(state.getScore()).toBe(0);
        expect(state.my_count).toBe(0);
    });
    test("setScore and increment update score properly", () => {
        const state = new MyState();
        state.setScore(2);
        expect(state.getScore()).toBe(2);

        state.increment();
        expect(state.getScore()).toBe(3);
    });
    test ("zeroScore resets score back to 0", () => {
        const state = new MyState();
        state.setScore(3);
        state.zeroScore();
        expect(state.getScore()).toBe(0);
    });
});
describe("MyState mdoel - functional tests with controller and Quiz", () => {
    beforeEach(() => {
        resetQuizState(my_state);
    });
    test("selecting correct and incorrect answers updates model state and displayed score", () => {
        render(<Quiz />);
        const correctOption = screen.getByLabelText("4");
        fireEvent.click(correctOption);
        
        expect(my_state.getScore()).toBe(1);
        expect(my_state.my_count).toBe(1);
        expect(screen.getByText(/Current Score:/i)).toHaveTextContent("1");
        const wrongOption = screen.getByLabelText("Stamford");
        fireEvent.click(wrongOption);
        expect(my_state.getScore()).toBe(1);
        expect(my_state.my_count).toBe(2);
    });
    test("recordAnswer updates state instance consistently", () => {
        const localState = new MyState();
        recordAnswer(localState, true);
        recordAnswer(localState, false);

        expect(localState.getScore()).toBe(1);
        expect(localState.my_count).toBe(2);
    });
});