/**
 * An excercise performed for 1 set
 */
export class Exercise {
    name: string;
    primaryTargets: Muscle[];
    secondaryTargets: Muscle[];

    // public constructor(name: string, primaryTargets: Muscle[], secondaryTargets: Muscle[]) {
    //     this.name = name;
    //     this.primaryTargets = primaryTargets;
    //     this.secondaryTargets = secondaryTargets;
    // }
    public constructor(arg: unknown) {
        const props = arg as Record<any, any>
        this.name = props.name;
        this.primaryTargets = props.primaryTargets;
        this.secondaryTargets = props.secondaryTargets;
    }

}

export interface Progress {
    increment: number;
    N: number;
    progressUnit: ProgressUnit;
}

export const enum ProgressUnit {
    KILOS,
    REPS,
    SECONDS
}

export interface WorkingSet {
    progress: Progress;
    reps: number;
    weight: number;
}

export interface TrainingDay {
    work: Technique[];
    name: String;
}

export interface TrainingUnit {
    name: string;
    days: TrainingDay[];
}

export interface Microcycle {
    name: string;
    description: string;
    trainingUnits: TrainingUnit[];
}

export interface Mesocycle {
    name: string;
    description: string;
    microcycles: Microcycle[];
}

export interface Technique {
    name: string;
    description: string;
}

export interface MayoSet {
    initialRest: number;
    rest: number;
    multiplier: number;
    exercise: Exercise;
    workingSet: WorkingSet;
}

export interface StraightSet extends Technique {
    excercise: Exercise;
    rest: number;
    workingSets: WorkingSet[];
}

export interface Muscle {
    name: string;
    antagonist: Muscle
}